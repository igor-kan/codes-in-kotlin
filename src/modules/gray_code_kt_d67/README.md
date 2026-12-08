# Binary-Reflected Gray Code Round-Trip Coder (`gray_code_kt_d67`)

> Category: **Bit Manipulation** | Language: **Kotlin 2.0**

## Overview

Converts between binary integers and binary-reflected Gray codes, where each successive code word differs from its predecessor in exactly one bit, supporting single-step encoding and a prefix-xor decoding loop.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(B) single shift and xor per code word for a B-bit value` |
| **Space Complexity** | `O(1) working state plus the emitted code array` |

## Mathematical & Safety Invariants

- Decoding an encoded value reproduces the input and consecutive code words differ in exactly one bit.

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
