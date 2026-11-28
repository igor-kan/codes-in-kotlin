# Dancing Links Algorithm X Exact Cover Solver (`dancing_links_exact_cover_kt_d61`)

> Category: **Exact Cover** | Language: **Kotlin 2.0**

## Overview

Solves the exact cover problem with Algorithm X over a toroidal doubly linked matrix, choosing the smallest open column and restoring links on backtrack to enumerate disjoint row coverings.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(2^C) search with near-constant column cover and uncover updates` |
| **Space Complexity** | `O(R * C) toroidal link arrays` |

## Mathematical & Safety Invariants

- Every reported solution covers each column exactly once, and overlapping rows are never selected together.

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
