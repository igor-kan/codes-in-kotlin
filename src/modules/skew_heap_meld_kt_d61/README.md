# Self-Adjusting Skew Heap Meldable Priority Queue (`skew_heap_meld_kt_d61`)

> Category: **Priority Queues** | Language: **Kotlin 2.0**

## Overview

Maintains a meldable min-priority queue as a self-adjusting skew heap where every merge unconditionally swaps children along the right spine, giving amortized logarithmic operations without stored ranks.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) amortized merge, push, and pop through right-spine swapping` |
| **Space Complexity** | `O(N) node arena` |

## Mathematical & Safety Invariants

- Draining a melded heap yields a non-decreasing sequence and the merged size equals the sum of both heap sizes.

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
