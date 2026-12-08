# Recursive Tower of Hanoi Move Sequencer (`tower_of_hanoi_kt_d66`)

> Category: **Recursion** | Language: **Kotlin 2.0**

## Overview

Generates the optimal legal move sequence for the Tower of Hanoi by recursing on the smaller stack, relocating the largest remaining disk, and recursing again onto the destination peg.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(2^N) move generation for N disks with T(N) = 2 T(N-1) + 1` |
| **Space Complexity** | `O(N) recursion depth plus O(2^N) move list` |

## Mathematical & Safety Invariants

- The move count equals 2^N - 1 and replaying the moves never places a larger disk on a smaller one.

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
