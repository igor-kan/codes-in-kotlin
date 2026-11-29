# Moore-Hodgson Minimum Tardy Job Scheduler (`moore_hodgson_scheduling_kt_d62`)

> Category: **Scheduling** | Language: **Kotlin 2.0**

## Overview

Minimizes the number of late jobs on a single machine by ordering jobs by due date and evicting the longest job whenever the accumulated processing time overruns a due date.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) due-date sort plus heap removals` |
| **Space Complexity** | `O(N) heap and order arrays` |

## Mathematical & Safety Invariants

- Completed jobs always meet their due dates in the kept order and the tardy count matches exhaustive subset search on small instances.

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
