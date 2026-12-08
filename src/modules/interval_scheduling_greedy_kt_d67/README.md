# Earliest-Finish Greedy Interval Scheduler (`interval_scheduling_greedy_kt_d67`)

> Category: **Greedy Algorithms** | Language: **Kotlin 2.0**

## Overview

Selects a maximum-cardinality set of pairwise non-overlapping intervals by sorting on finish time and greedily admitting each interval that starts at or after the last accepted finish.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) sort by finish time plus an O(N) compatibility scan` |
| **Space Complexity** | `O(N) interval list and the chosen subset` |

## Mathematical & Safety Invariants

- Chosen intervals never overlap and no additional input interval can be inserted into the result.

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
