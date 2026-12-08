# Four-Connectivity Flood Fill Region Painter (`flood_fill_region_kt_d66`)

> Category: **Grid Algorithms** | Language: **Kotlin 2.0**

## Overview

Repaints a connected same-colour region of a two-dimensional integer grid using an iterative four-neighbour flood fill that tracks each frontier cell on an explicit stack.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(R * C) visited-cell work over an R by C grid` |
| **Space Complexity** | `O(R * C) explicit stack in the worst case` |

## Mathematical & Safety Invariants

- The returned change count equals the size of the replaced region and a second identical call reports no further changes.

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
