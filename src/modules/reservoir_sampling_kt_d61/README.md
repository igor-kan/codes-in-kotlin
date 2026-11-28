# Fixed-Capacity Reservoir Sampling Stream Selector (`reservoir_sampling_kt_d61`)

> Category: **Randomized Algorithms** | Language: **Kotlin 2.0**

## Overview

Selects a uniform random sample of exactly K elements from an unbounded stream using Algorithm R: the first K are retained and each later element replaces a random reservoir slot with probability K / n.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) amortized per streamed element` |
| **Space Complexity** | `O(K) reservoir storage` |

## Mathematical & Safety Invariants

- Reservoir never exceeds capacity, total count is exact, and samples always come from the observed stream.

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
