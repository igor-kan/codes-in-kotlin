# Euler Linear Sieve Prime Generator (`linear_sieve_primes_kt_d62`)

> Category: **Number Theory** | Language: **Kotlin 2.0**

## Overview

Enumerates all primes up to a bound in linear time by marking each composite exactly once with its smallest prime factor and also exposes that factor table.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N) composite marking through smallest-prime-factor filtering` |
| **Space Complexity** | `O(N)` |

## Mathematical & Safety Invariants

- Generated primes match trial division and every composite's stored smallest prime factor divides it with a prime quotient.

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
