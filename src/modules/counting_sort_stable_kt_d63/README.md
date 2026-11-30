# Stable Counting Sort for Bounded Non-Negative Integers (`counting_sort_stable_kt_d63`)

> Category: **Sorting** | Language: **Kotlin 2.0**

## Overview

Sorts bounded non-negative integers in linear time by counting frequencies, prefix-summing the counts, and placing elements in reverse input order to preserve stability.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N + K) frequency prefix sum and reverse placement` |
| **Space Complexity** | `O(N + K) count array and output buffer` |

## Mathematical & Safety Invariants

- Output is non-decreasing, has identical length, and preserves the relative order of equal keys.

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
