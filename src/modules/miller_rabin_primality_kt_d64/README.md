# Miller-Rabin Deterministic 64-Bit Primality Tester (`miller_rabin_primality_kt_d64`)

> Category: **Number Theory** | Language: **Kotlin 2.0**

## Overview

Decides primality of 64-bit integers with the Miller-Rabin strong probable-prime test over a fixed witness set, using BigInteger modular exponentiation to avoid intermediate overflow.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(K log^2 N) modular exponentiations over K witnesses` |
| **Space Complexity** | `O(1) auxiliary state` |

## Mathematical & Safety Invariants

- Every returned prime is a strong probable prime under all witnesses and every composite is rejected while the witness set covers all 64-bit inputs.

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
