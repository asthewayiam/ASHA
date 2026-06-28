#!/usr/bin/env python3
"""
embed.py – ASHA Copilot Corpus Pipeline: Embedding & FAISS Indexing
====================================================================

Embeds chunked text using ``paraphrase-multilingual-MiniLM-L12-v2``,
L2-normalises all vectors, and builds a FAISS ``IndexFlatIP`` index
(inner product on unit vectors = cosine similarity).

Usage:
    python embed.py
    python embed.py --chunks ./output/chunks.json --output_dir ./output
"""

from __future__ import annotations

import argparse
import json
import logging
import sys
from pathlib import Path
from typing import Any

import faiss
import numpy as np
from sentence_transformers import SentenceTransformer
from tqdm import tqdm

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
MODEL_NAME: str = "paraphrase-multilingual-MiniLM-L12-v2"
BATCH_SIZE: int = 64

# ---------------------------------------------------------------------------
# I/O helpers
# ---------------------------------------------------------------------------

def load_chunks(chunks_path: Path) -> list[dict[str, Any]]:
    """Load the chunks JSON produced by ``chunk.py``."""
    with open(chunks_path, encoding="utf-8") as fh:
        data: list[dict[str, Any]] = json.load(fh)
    logger.info("Loaded %d chunks from %s", len(data), chunks_path)
    return data


def save_metadata(chunks: list[dict[str, Any]], output_path: Path) -> None:
    """Save chunk metadata + text (embeddings stripped) to JSON."""
    # Ensure no stray 'embedding' key leaks into the output
    cleaned = [
        {k: v for k, v in chunk.items() if k != "embedding"}
        for chunk in chunks
    ]
    output_path.parent.mkdir(parents=True, exist_ok=True)
    with open(output_path, "w", encoding="utf-8") as fh:
        json.dump(cleaned, fh, ensure_ascii=False, indent=2)
    logger.info("✅ Saved chunk metadata → %s", output_path)


# ---------------------------------------------------------------------------
# Embedding
# ---------------------------------------------------------------------------

def embed_chunks(
    texts: list[str],
    model: SentenceTransformer,
    batch_size: int = BATCH_SIZE,
) -> np.ndarray:
    """Embed *texts* in batches and return L2-normalised vectors.

    Parameters
    ----------
    texts : list[str]
        Text strings to embed.
    model : SentenceTransformer
        Pre-loaded sentence-transformers model.
    batch_size : int
        Number of texts per encoding batch.

    Returns
    -------
    np.ndarray
        Matrix of shape ``(len(texts), dim)`` with unit-length rows.
    """
    all_embeddings: list[np.ndarray] = []
    total_batches = (len(texts) + batch_size - 1) // batch_size

    for i in tqdm(range(0, len(texts), batch_size),
                  total=total_batches,
                  desc="Embedding",
                  unit="batch"):
        batch = texts[i : i + batch_size]
        vecs = model.encode(batch, show_progress_bar=False, convert_to_numpy=True)
        all_embeddings.append(vecs)

    matrix = np.vstack(all_embeddings).astype(np.float32)

    # L2 normalise so inner product == cosine similarity
    norms = np.linalg.norm(matrix, axis=1, keepdims=True)
    norms = np.where(norms == 0, 1, norms)  # avoid division by zero
    matrix = matrix / norms

    return matrix


# ---------------------------------------------------------------------------
# FAISS index
# ---------------------------------------------------------------------------

def build_faiss_index(vectors: np.ndarray) -> faiss.IndexFlatIP:
    """Build and populate a FAISS inner-product index.

    Because vectors are already L2-normalised, ``IndexFlatIP`` produces
    cosine-similarity scores.
    """
    dim = vectors.shape[1]
    index = faiss.IndexFlatIP(dim)
    index.add(vectors)
    logger.info("Built FAISS IndexFlatIP: %d vectors × %d dims", index.ntotal, dim)
    return index


# ---------------------------------------------------------------------------
# CLI
# ---------------------------------------------------------------------------

def parse_args(argv: list[str] | None = None) -> argparse.Namespace:
    """Parse command-line arguments."""
    parser = argparse.ArgumentParser(
        description="Embed ASHA Copilot chunks and build a FAISS index.",
    )
    parser.add_argument(
        "--chunks",
        type=Path,
        default=Path(__file__).resolve().parent / "output" / "chunks.json",
        help="Path to chunks.json (default: ./output/chunks.json)",
    )
    parser.add_argument(
        "--output_dir",
        type=Path,
        default=Path(__file__).resolve().parent / "output",
        help="Directory for output artefacts (default: ./output)",
    )
    parser.add_argument(
        "--model",
        type=str,
        default=MODEL_NAME,
        help=f"Sentence-transformers model name (default: {MODEL_NAME})",
    )
    parser.add_argument(
        "--batch_size",
        type=int,
        default=BATCH_SIZE,
        help=f"Encoding batch size (default: {BATCH_SIZE})",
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
    """Run the full embedding + indexing pipeline."""
    args = parse_args(argv)

    if args.verbose:
        logging.getLogger().setLevel(logging.DEBUG)

    logger.info("=" * 60)
    logger.info("ASHA Copilot – Embedding & FAISS Index Pipeline")
    logger.info("=" * 60)
    logger.info("Chunks file: %s", args.chunks)
    logger.info("Output dir : %s", args.output_dir)
    logger.info("Model      : %s", args.model)
    logger.info("Batch size : %d", args.batch_size)

    # 1. Load chunks
    if not args.chunks.is_file():
        logger.error("Chunks file not found: %s", args.chunks)
        sys.exit(1)

    chunks = load_chunks(args.chunks)
    if not chunks:
        logger.error("No chunks to embed.")
        sys.exit(1)

    texts = [c["text"] for c in chunks]

    # 2. Load model
    logger.info("Loading model '%s' …", args.model)
    model = SentenceTransformer(args.model)
    logger.info("Model loaded.  Embedding dimension: %d", model.get_sentence_embedding_dimension())

    # 3. Embed
    vectors = embed_chunks(texts, model, batch_size=args.batch_size)

    # 4. Build FAISS index
    index = build_faiss_index(vectors)

    # 5. Save outputs
    args.output_dir.mkdir(parents=True, exist_ok=True)

    faiss_path = args.output_dir / "nrhm_index.faiss"
    faiss.write_index(index, str(faiss_path))
    logger.info("✅ Saved FAISS index → %s", faiss_path)

    meta_path = args.output_dir / "chunks.json"
    save_metadata(chunks, meta_path)

    # 6. Summary
    index_size_mb = faiss_path.stat().st_size / (1024 * 1024)
    logger.info("-" * 40)
    logger.info("Summary")
    logger.info("  Total chunks     : %d", len(chunks))
    logger.info("  Embedding dim    : %d", vectors.shape[1])
    logger.info("  Index vectors    : %d", index.ntotal)
    logger.info("  Index file size  : %.2f MB", index_size_mb)
    logger.info("-" * 40)


if __name__ == "__main__":
    main()
