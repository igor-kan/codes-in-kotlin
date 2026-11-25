# Amortized Sliding-Window Timestamp Log Rate Limiter (`sliding_log_rate_kt_d60`)

> Category: **Rate Limiting** | Language: **Kotlin 2.0**

## Overview

Tracks exact request timestamps inside a double-ended queue and evicts expired events outside [now - window + 1, now] before admitting traffic.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(1) amortized head eviction per request` |
| **Space Complexity** | `O(K) active timestamps` |

## Mathematical & Safety Invariants

- Active event timestamps strictly fit within configured quota and window.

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
