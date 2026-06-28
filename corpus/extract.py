#!/usr/bin/env python3
"""
extract.py – ASHA Copilot Corpus Pipeline: PDF Text Extraction
===============================================================

Extracts text from NRHM PDF documents using pdfplumber with
header/footer cropping, artefact cleaning, and structured JSON output.

Usage:
    python extract.py
    python extract.py --pdf_dir ./pdfs --output_dir ./output
"""

from __future__ import annotations

import argparse
import json
import logging
import re
import sys
from pathlib import Path
from typing import Any

import pdfplumber

# ---------------------------------------------------------------------------
# Logging setup
# ---------------------------------------------------------------------------
logging.basicConfig(
    level=logging.INFO,
    format="%(asctime)s | %(levelname)-7s | %(message)s",
    datefmt="%Y-%m-%d %H:%M:%S",
)
logger = logging.getLogger(__name__)

# ---------------------------------------------------------------------------
# Constants
# ---------------------------------------------------------------------------
HEADER_CROP_PX: int = 50   # pixels to crop from top of each page
FOOTER_CROP_PX: int = 50   # pixels to crop from bottom of each page

# Regex patterns for common PDF artefacts
_RE_PAGE_NUMBER = re.compile(
    r"(?m)"                          # multiline
    r"(?:^[ \t]*\d{1,4}[ \t]*$)"     # standalone page-number line
)

_RE_EXCESSIVE_WHITESPACE = re.compile(r"[ \t]{3,}")         # 3+ spaces/tabs
_RE_EXCESSIVE_NEWLINES   = re.compile(r"\n{3,}")            # 3+ blank lines
_RE_DEVANAGARI_LATIN_GAP = re.compile(
    r"([\u0900-\u097F])\s{2,}([A-Za-z])"                    # Hindi → Latin
    r"|"
    r"([A-Za-z])\s{2,}([\u0900-\u097F])"                    # Latin → Hindi
)

# Common repeated header/footer phrases found in NRHM docs
_REPEATED_HEADER_FOOTER_PATTERNS: list[re.Pattern[str]] = [
    re.compile(r"(?i)national\s+rural\s+health\s+mission", re.IGNORECASE),
    re.compile(r"(?i)ministry\s+of\s+health\s+and?\s+family\s+welfare", re.IGNORECASE),
    re.compile(r"(?i)government\s+of\s+india", re.IGNORECASE),
    re.compile(r"(?i)page\s*\d+\s*of\s*\d+", re.IGNORECASE),
    re.compile(r"(?i)confidential", re.IGNORECASE),
]


# ---------------------------------------------------------------------------
# Text cleaning helpers
# ---------------------------------------------------------------------------

def _crop_page(page: pdfplumber.page.Page) -> pdfplumber.page.Page:
    """Return a cropped version of *page* with header and footer sliced off.

    The crop box is clamped so it never exceeds the actual page dimensions.
    """
    bbox = page.bbox  # (x0, y0, x1, y1)
    top    = min(bbox[1] + HEADER_CROP_PX, bbox[3])
    bottom = max(bbox[3] - FOOTER_CROP_PX, top)
    return page.crop((bbox[0], top, bbox[2], bottom))


def _clean_text(raw: str) -> str:
    """Apply all artefact-removal heuristics to *raw* extracted text."""
    text = raw

    # 1. Strip standalone page numbers (top/bottom of page)
    text = _RE_PAGE_NUMBER.sub("", text)

    # 2. Remove common repeated header/footer phrases
    for pattern in _REPEATED_HEADER_FOOTER_PATTERNS:
        text = pattern.sub("", text)

    # 3. Normalise excessive whitespace
    text = _RE_EXCESSIVE_WHITESPACE.sub(" ", text)
    text = _RE_EXCESSIVE_NEWLINES.sub("\n\n", text)

    # 4. Fix mixed Hindi-English spacing (collapse 2+ spaces to one)
    def _collapse_gap(m: re.Match[str]) -> str:
        groups = m.groups()
        if groups[0] is not None:
            return f"{groups[0]} {groups[1]}"
        return f"{groups[2]} {groups[3]}"

    text = _RE_DEVANAGARI_LATIN_GAP.sub(_collapse_gap, text)

    # 5. Final strip
    text = text.strip()
    return text


# ---------------------------------------------------------------------------
# Core extraction
# ---------------------------------------------------------------------------

def extract_pdf(pdf_path: Path) -> list[dict[str, Any]]:
    """Extract and clean text from every page of a single PDF.

    Returns a list of dicts: ``{filename, page_num, text}``.
    Corrupt / unreadable pages are skipped with a warning.
    """
    pages: list[dict[str, Any]] = []
    filename = pdf_path.name

    try:
        with pdfplumber.open(pdf_path) as pdf:
            total_pages = len(pdf.pages)
            logger.info("  📄 %s – %d page(s)", filename, total_pages)

            for idx, page in enumerate(pdf.pages, start=1):
                try:
                    cropped = _crop_page(page)
                    raw_text = cropped.extract_text() or ""
                    cleaned  = _clean_text(raw_text)

                    if cleaned:
                        pages.append({
                            "filename": filename,
                            "page_num": idx,
                            "text": cleaned,
                        })
                    else:
                        logger.debug("  ⚠ %s p.%d – empty after cleaning", filename, idx)

                except Exception as exc:  # noqa: BLE001
                    logger.warning("  ⚠ %s p.%d – skipped (%s)", filename, idx, exc)

    except Exception as exc:  # noqa: BLE001
        logger.error("  ✖ Could not open %s – skipping (%s)", filename, exc)

    return pages


def extract_all(pdf_dir: Path) -> list[dict[str, Any]]:
    """Walk *pdf_dir*, extract every ``*.pdf``, return combined page list."""
    pdf_files = sorted(pdf_dir.glob("*.pdf"))
    if not pdf_files:
        logger.warning("No PDF files found in %s", pdf_dir)
        return []

    logger.info("Found %d PDF(s) in %s", len(pdf_files), pdf_dir)

    all_pages: list[dict[str, Any]] = []
    for pdf_path in pdf_files:
        all_pages.extend(extract_pdf(pdf_path))

    logger.info("Extracted %d non-empty pages total.", len(all_pages))
    return all_pages


# ---------------------------------------------------------------------------
# I/O
# ---------------------------------------------------------------------------

def save_results(pages: list[dict[str, Any]], output_path: Path) -> None:
    """Write extracted pages to a JSON file."""
    output_path.parent.mkdir(parents=True, exist_ok=True)
    with open(output_path, "w", encoding="utf-8") as fh:
        json.dump(pages, fh, ensure_ascii=False, indent=2)
    logger.info("✅ Saved %d pages → %s", len(pages), output_path)


# ---------------------------------------------------------------------------
# CLI
# ---------------------------------------------------------------------------

def parse_args(argv: list[str] | None = None) -> argparse.Namespace:
    """Parse command-line arguments."""
    parser = argparse.ArgumentParser(
        description="Extract text from NRHM PDFs for the ASHA Copilot corpus.",
    )
    parser.add_argument(
        "--pdf_dir",
        type=Path,
        default=Path(__file__).resolve().parent / "pdfs",
        help="Directory containing PDF files (default: ./pdfs)",
    )
    parser.add_argument(
        "--output_dir",
        type=Path,
        default=Path(__file__).resolve().parent / "output",
        help="Directory for output JSON (default: ./output)",
    )
    parser.add_argument(
        "--verbose", "-v",
        action="store_true",
        help="Enable DEBUG-level logging.",
    )
    return parser.parse_args(argv)


# ---------------------------------------------------------------------------
# Entry point
# ---------------------------------------------------------------------------

def main(argv: list[str] | None = None) -> None:
    """Run the full extraction pipeline."""
    args = parse_args(argv)

    if args.verbose:
        logging.getLogger().setLevel(logging.DEBUG)

    logger.info("=" * 60)
    logger.info("ASHA Copilot – PDF Extraction Pipeline")
    logger.info("=" * 60)
    logger.info("PDF dir   : %s", args.pdf_dir)
    logger.info("Output dir: %s", args.output_dir)

    if not args.pdf_dir.is_dir():
        logger.error("PDF directory does not exist: %s", args.pdf_dir)
        sys.exit(1)

    pages = extract_all(args.pdf_dir)

    output_file = args.output_dir / "extracted_pages.json"
    save_results(pages, output_file)

    # Summary
    unique_files = {p["filename"] for p in pages}
    logger.info("-" * 40)
    logger.info("Summary")
    logger.info("  PDFs processed : %d", len(unique_files))
    logger.info("  Pages extracted: %d", len(pages))
    total_chars = sum(len(p["text"]) for p in pages)
    logger.info("  Total chars    : %s", f"{total_chars:,}")
    logger.info("-" * 40)


if __name__ == "__main__":
    main()
