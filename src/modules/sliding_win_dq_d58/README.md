# Kotlin ArrayDeque Monotonic Sliding Maximum (`sliding_win_dq_d58`)

> Category: **Sliding Window** | Language: **Kotlin 2.0**

## Overview

Computes exact K-width contiguous subarray maxima cleanly in one ArrayDeque sweep.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) amortized` |
| **Space Complexity** | `O(K)` |

## Mathematical & Safety Invariants

- Window maximum count equals N - K + 1 and bounds all enclosed slice values.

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
