# Weighted 4-Neighbor 2D Grid Dijkstra Solver (`dijkstra_grid_path_d56`)

> Category: **Grid Pathfinding** | Language: **Kotlin 2.0**

## Overview

Finds minimum traversal cost from (0, 0) to (R-1, C-1) on positive-weighted rectangular grids using a PriorityQueue relaxation loop.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(R * C * log(R * C))` |
| **Space Complexity** | `O(R * C)` |

## Mathematical & Safety Invariants

- Shortest grid path sum satisfies cost >= start + end cell entry weights.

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
