# Earliest-Finish Activity Selection (`activity_selection_kt_d69`)

> Category: **Greedy Algorithms** | Language: **Kotlin 2.0**

## Overview

Selects a maximum-cardinality set of mutually compatible intervals by sorting on finish times and greedily accepting each activity whose start is at or after the finish of the last accepted activity.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) sorting plus O(N) greedy scan` |
| **Space Complexity** | `O(N) chosen activity list` |

## Mathematical & Safety Invariants

- Chosen activities are pairwise non-overlapping and the count matches exhaustive search on small inputs.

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
