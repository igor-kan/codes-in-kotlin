# Damm Quasigroup Check-Digit Validator (`damm_check_digit_kt_d66`)

> Category: **Error Detection** | Language: **Kotlin 2.0**

## Overview

Computes and validates Damm check digits with a totally anti-symmetric quasigroup table, so any single-digit substitution or adjacent transposition changes the final interim value away from zero.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) single digit pass over an N-digit payload` |
| **Space Complexity** | `O(1) interim state plus a fixed quasigroup table` |

## Mathematical & Safety Invariants

- Every payload appended with its computed check digit validates, while changing any single digit invalidates the result.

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
