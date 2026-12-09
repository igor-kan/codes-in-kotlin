# Longest Common Subsequence Length and Reconstruction (`longest_common_subsequence_kt_d68`)

> Category: **Dynamic Programming** | Language: **Kotlin 2.0**

## Overview

Computes the longest common subsequence length of two strings with a rolling dynamic-programming row and reconstructs one optimal subsequence from the full table by walking the predecessor decisions.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(M * N) dynamic program over source length M and target length N` |
| **Space Complexity** | `O(N) rolling row for the length pass plus O(M * N) for reconstruction` |

## Mathematical & Safety Invariants

- Reconstructed subsequences have the reported optimal length and are subsequences of both inputs.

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
