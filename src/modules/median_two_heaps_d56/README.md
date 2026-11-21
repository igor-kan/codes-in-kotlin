# Balanced Dual-Heap Online Streaming Median Tracker (`median_two_heaps_d56`)

> Category: **Order Statistics** | Language: **Kotlin 2.0**

## Overview

Maintains exact running median values over unbounded numeric streams using balanced lower max-heap and upper min-heap priority queues.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) insert, O(1) median` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Running median matches sorted middle value after every incremental insert.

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
