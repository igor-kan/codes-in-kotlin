# Non-Overlapping Integer Span Containment Index (`disjoint_intervals_d56`)

> Category: **Geometry & Ranges** | Language: **Kotlin 2.0**

## Overview

Stores sorted disjoint closed intervals [lo, hi] and answers integer point inclusion in O(log N) binary search.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) binary range probe` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Point queries agree with linear membership across all closed spans cleanly.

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
