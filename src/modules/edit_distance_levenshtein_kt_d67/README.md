# Levenshtein Edit-Distance Dynamic Program (`edit_distance_levenshtein_kt_d67`)

> Category: **String Algorithms** | Language: **Kotlin 2.0**

## Overview

Computes the Levenshtein distance between two strings as the minimum number of single-character insertions, deletions, and substitutions, keeping only the previous dynamic-programming row.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(M * N) dynamic program over source length M and target length N` |
| **Space Complexity** | `O(N) rolling row storage` |

## Mathematical & Safety Invariants

- Identical strings have distance zero, distance is symmetric, and the empty string distance equals the other length.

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
