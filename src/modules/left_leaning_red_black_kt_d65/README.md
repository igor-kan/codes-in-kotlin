# Left-Leaning Red-Black Tree Ordered Set (`left_leaning_red_black_kt_d65`)

> Category: **Balanced Trees** | Language: **Kotlin 2.0**

## Overview

Maintains an ordered integer set as a left-leaning red-black tree, restoring the one-red-link-left invariant after every insertion with color flips and single rotations.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(log N) insertion and membership with color-flip balancing` |
| **Space Complexity** | `O(N) nodes with a single color bit per node` |

## Mathematical & Safety Invariants

- In-order traversal is strictly sorted, duplicate additions are ignored, and the tree height stays logarithmic for ascending input.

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
