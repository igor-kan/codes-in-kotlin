# Prim Lazy-Heap Minimum Spanning Tree Builder (`prim_mst_kt_d64`)

> Category: **Graph Algorithms** | Language: **Kotlin 2.0**

## Overview

Grows a minimum spanning forest from a start vertex by repeatedly extracting the cheapest frontier edge from a lazy priority queue and skipping arcs whose endpoints are already absorbed.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O((V + E) log V) lazy priority-queue frontier expansion` |
| **Space Complexity** | `O(V + E) adjacency and heap entries` |

## Mathematical & Safety Invariants

- The returned weight equals the minimum spanning forest weight and never exceeds the weight of any alternative acyclic edge subset.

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
