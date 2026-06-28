#!/usr/bin/env python3
"""
chunk.py – ASHA Copilot Corpus Pipeline: Protocol-Aware Chunking
================================================================

Splits extracted page text into semantically meaningful chunks
aligned with NRHM protocol structure (sections, steps, protocols).

Long sections are sentence-split with nltk and reassembled into
600–800 character chunks with 150-character overlap.  Sentences
are **never** split mid-way.

Usage:
    python chunk.py
    python chunk.py --input extracted_pages.json --output_dir ./output
"""

from __future__ import annotations

import argparse
import json
import logging
import re
import sys
from pathlib import Path
from typing import Any

import nltk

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
# NLTK punkt tokenizer – download if missing
# ---------------------------------------------------------------------------

def _ensure_nltk_punkt() -> None:
    """Download the NLTK Punkt tokenizer data if not already present."""
    try:
        nltk.data.find("tokenizers/punkt_tab")
        logger.debug("NLTK punkt_tab tokenizer already available.")
    except LookupError:
        logger.info("Downloading NLTK punkt_tab tokenizer data …")
        nltk.download("punkt_tab", quiet=True)


_ensure_nltk_punkt()

# ---------------------------------------------------------------------------
# Constants & patterns
# ---------------------------------------------------------------------------
MIN_CHUNK_CHARS: int = 600
MAX_CHUNK_CHARS: int = 800
OVERLAP_CHARS:   int = 150

# Section header regex patterns (compiled once)
_SECTION_PATTERNS: list[tuple[str, re.Pattern[str]]] = [
    ("numbered",  re.compile(r"^\d+\.\d+\s+.+")),            # e.g. '3.2 Antenatal Care'
    ("allcaps",   re.compile(r"^[A-Z][A-Z\s]{3,}:?$")),      # e.g. 'REFERRAL CRITERIA:'
    ("step",      re.compile(r"^Step\s+\d+", re.IGNORECASE)), # e.g. 'Step 3'
    ("protocol",  re.compile(r"^Protocol\s+for", re.IGNORECASE)),  # e.g. 'Protocol for …'
]


# ---------------------------------------------------------------------------
# Section splitting
# ---------------------------------------------------------------------------

def _split_into_sections(text: str) -> list[tuple[str, str]]:
    """Split *text* on recognised section headers.

    Returns a list of ``(header, body)`` tuples.  The first tuple's
    header may be empty if text starts without a recognised header.
    """
    lines = text.split("\n")
    sections: list[tuple[str, str]] = []

    current_header = ""
    current_lines: list[str] = []

    for line in lines:
        stripped = line.strip()
        matched = False

        for _kind, pattern in _SECTION_PATTERNS:
            if pattern.match(stripped):
                # Flush previous section
                if current_lines or current_header:
                    sections.append((current_header, "\n".join(current_lines).strip()))
                current_header = stripped
                current_lines = []
                matched = True
                break

        if not matched:
            current_lines.append(line)

    # Flush last section
    if current_lines or current_header:
        sections.append((current_header, "\n".join(current_lines).strip()))

    return sections


# ---------------------------------------------------------------------------
# Sentence-level chunking with overlap
# ---------------------------------------------------------------------------

def _sentence_chunk(text: str) -> list[str]:
    """Split *text* into chunks of 600–800 chars with 150-char overlap.

    Uses ``nltk.sent_tokenize`` so sentences are never broken mid-way.
    If a single sentence exceeds ``MAX_CHUNK_CHARS`` it is kept whole
    (we never split mid-sentence).
    """
    sentences = nltk.sent_tokenize(text)
    if not sentences:
        return []

    chunks: list[str] = []
    current_parts: list[str] = []
    current_len: int = 0

    for sent in sentences:
        sent_len = len(sent)

        # Would adding this sentence exceed the max?
        if current_len + sent_len > MAX_CHUNK_CHARS and current_parts:
            # Flush current chunk
            chunk_text = " ".join(current_parts)
            chunks.append(chunk_text)

            # Build overlap: walk backwards to get ~OVERLAP_CHARS
            overlap_parts: list[str] = []
            overlap_len = 0
            for part in reversed(current_parts):
                if overlap_len + len(part) > OVERLAP_CHARS and overlap_parts:
                    break
                overlap_parts.insert(0, part)
                overlap_len += len(part)

            current_parts = overlap_parts
            current_len = sum(len(p) for p in current_parts)

        current_parts.append(sent)
        current_len += sent_len

    # Flush remaining
    if current_parts:
        chunks.append(" ".join(current_parts))

    return chunks


# ---------------------------------------------------------------------------
# Main chunking logic
# ---------------------------------------------------------------------------

def chunk_pages(pages: list[dict[str, Any]]) -> list[dict[str, Any]]:
    """Convert extracted pages into protocol-aware chunks.

    Parameters
    ----------
    pages : list[dict]
        Each dict must have keys ``filename``, ``page_num``, ``text``.

    Returns
    -------
    list[dict]
        Each chunk dict: ``{chunk_id, source_file, page_num,
        section_header, text, char_count}``.
    """
    all_chunks: list[dict[str, Any]] = []
    chunk_counter = 0

    for page in pages:
        filename = page["filename"]
        page_num = page["page_num"]
        text     = page["text"]

        sections = _split_into_sections(text)

        for header, body in sections:
            if not body:
                continue

            # Short section → single chunk
            if len(body) <= MAX_CHUNK_CHARS:
                chunk_counter += 1
                all_chunks.append({
                    "chunk_id": f"chunk_{chunk_counter:05d}",
                    "source_file": filename,
                    "page_num": page_num,
                    "section_header": header,
                    "text": body,
                    "char_count": len(body),
                })
            else:
                # Long section → sentence-split & reassemble
                sub_chunks = _sentence_chunk(body)
                for sc in sub_chunks:
                    chunk_counter += 1
                    all_chunks.append({
                        "chunk_id": f"chunk_{chunk_counter:05d}",
                        "source_file": filename,
                        "page_num": page_num,
                        "section_header": header,
                        "text": sc,
                        "char_count": len(sc),
                    })

    logger.info("Created %d chunks from %d pages.", len(all_chunks), len(pages))
    return all_chunks


# ---------------------------------------------------------------------------
# I/O helpers
# ---------------------------------------------------------------------------

def load_pages(input_path: Path) -> list[dict[str, Any]]:
    """Load extracted pages JSON produced by ``extract.py``."""
    with open(input_path, encoding="utf-8") as fh:
        data: list[dict[str, Any]] = json.load(fh)
    logger.info("Loaded %d pages from %s", len(data), input_path)
    return data


def save_chunks(chunks: list[dict[str, Any]], output_path: Path) -> None:
    """Write chunk list to a JSON file."""
    output_path.parent.mkdir(parents=True, exist_ok=True)
    with open(output_path, "w", encoding="utf-8") as fh:
        json.dump(chunks, fh, ensure_ascii=False, indent=2)
    logger.info("✅ Saved %d chunks → %s", len(chunks), output_path)


# ---------------------------------------------------------------------------
# CLI
# ---------------------------------------------------------------------------

def parse_args(argv: list[str] | None = None) -> argparse.Namespace:
    """Parse command-line arguments."""
    parser = argparse.ArgumentParser(
        description="Protocol-aware chunking for ASHA Copilot corpus.",
    )
    parser.add_argument(
        "--input",
        type=Path,
        default=Path(__file__).resolve().parent / "output" / "extracted_pages.json",
        help="Path to extracted_pages.json (default: ./output/extracted_pages.json)",
    )
    parser.add_argument(
        "--output_dir",
        type=Path,
        default=Path(__file__).resolve().parent / "output",
        help="Directory for output chunks JSON (default: ./output)",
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
    """Run the full chunking pipeline."""
    args = parse_args(argv)

    if args.verbose:
        logging.getLogger().setLevel(logging.DEBUG)

    logger.info("=" * 60)
    logger.info("ASHA Copilot – Protocol-Aware Chunking Pipeline")
    logger.info("=" * 60)
    logger.info("Input : %s", args.input)
    logger.info("Output: %s", args.output_dir)

    if not args.input.is_file():
        logger.error("Input file not found: %s", args.input)
        sys.exit(1)

    pages  = load_pages(args.input)
    chunks = chunk_pages(pages)

    output_file = args.output_dir / "chunks.json"
    save_chunks(chunks, output_file)

    # Summary
    char_counts = [c["char_count"] for c in chunks]
    if char_counts:
        avg = sum(char_counts) / len(char_counts)
        logger.info("-" * 40)
        logger.info("Summary")
        logger.info("  Total chunks : %d", len(chunks))
        logger.info("  Avg chars    : %.0f", avg)
        logger.info("  Min chars    : %d", min(char_counts))
        logger.info("  Max chars    : %d", max(char_counts))
        logger.info("-" * 40)


if __name__ == "__main__":
    main()
