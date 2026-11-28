# MinHash Banded LSH Jaccard Similarity Index (`minhash_lsh_similarity_kt_d61`)

> Category: **Similarity Search** | Language: **Kotlin 2.0**

## Overview

Builds MinHash signatures with independent seeded token hashes and buckets signature bands into LSH keys so near-duplicate shingle sets become candidate pairs.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(H * S) signature build plus O(B * R) band hashing per item` |
| **Space Complexity** | `O(H * N) signatures plus O(N * B) bucket entries` |

## Mathematical & Safety Invariants

- Identical shingle sets produce identical signatures and a unit Jaccard estimate, while disjoint sets stay far below one.

## Module Architecture

| File | Lifecycle Role |
| :--- | :--- |
| `Types.kt` | Stage 01 |
| `Errors.kt` | Stage 02 |
| `Contract.kt` | Stage 03 |
| `Core.kt` | Stage 04 |
| `Validation.kt` | Stage 05 |
| `FastPath.kt` | Stage 06 |
| `Concurrent.kt` | Stage 07 |
| `Invariants.kt` | Stage 08 |
| `UnitTests.kt` | Stage 09 |
| `PropertyTests.kt` | Stage 10 |
| `Benchmark.kt` | Stage 11 |
| `README.md` | Stage 12 |

## Verification & Execution Example

```text
kotlinc *.kt -include-runtime -d module.jar && java -jar module.jar
```

---
© 2026 Igor Kan
