# Longest Common Subsequence Length and Reconstruction (`longest_common_subseq_kt_d63`)

> Category: **String Algorithms** | Language: **Kotlin 2.0**

## Overview

Computes the length of the longest common subsequence of two strings and reconstructs one optimal subsequence by backtracking through the dynamic-programming table.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(M * N) dynamic-programming table plus O(M + N) backtrack` |
| **Space Complexity** | `O(M * N) DP table` |

## Mathematical & Safety Invariants

- The reconstructed subsequence is a subsequence of both inputs and its length equals the reported table value.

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
