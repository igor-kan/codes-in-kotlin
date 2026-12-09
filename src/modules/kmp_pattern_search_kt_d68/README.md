# Knuth-Morris-Pratt Pattern Occurrence Finder (`kmp_pattern_search_kt_d68`)

> Category: **String Algorithms** | Language: **Kotlin 2.0**

## Overview

Finds every occurrence of a pattern in a text with the Knuth-Morris-Pratt failure function, skipping redundant comparisons by falling back along the longest proper prefix-suffix matches.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N + M) preprocessing and scan over text length N and pattern length M` |
| **Space Complexity** | `O(M) failure-function table` |

## Mathematical & Safety Invariants

- Every reported offset begins a true pattern occurrence and no occurrence is missed.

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
