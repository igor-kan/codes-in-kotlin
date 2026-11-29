# HyperLogLog Probabilistic Cardinality Estimator (`hyperloglog_estimator_kt_d62`)

> Category: **Probabilistic Sketches** | Language: **Kotlin 2.0**

## Overview

Estimates distinct cardinality from a stream by hashing each item, recording the longest run of leading zeros in a register, and combining registers with a harmonic mean and small-range correction.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) register update per item plus O(2^p) estimate scan` |
| **Space Complexity** | `O(2^p) register banks` |

## Mathematical & Safety Invariants

- Empty sketches estimate zero, repeated duplicate inserts do not increase the estimate, and large distinct streams stay within a fixed relative error band.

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
