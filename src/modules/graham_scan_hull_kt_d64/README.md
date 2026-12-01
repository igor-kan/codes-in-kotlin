# Graham Scan Convex Hull with Polar Ordering (`graham_scan_hull_kt_d64`)

> Category: **Geometry** | Language: **Kotlin 2.0**

## Overview

Computes the convex hull of a planar point set by choosing the lowest anchor, sorting other points by polar angle, and maintaining a counter-clockwise stack while discarding collinear or right-turning triples.

## Complexity Guarantees

| Metric | Asymptotic Bound |
| :--- | :--- |
| **Time Complexity** | `O(N log N) polar sort plus O(N) stack sweep` |
| **Space Complexity** | `O(N) point and hull buffers` |

## Mathematical & Safety Invariants

- The hull vertices are returned in counter-clockwise order, interior points are excluded, and collinear boundary points collapse to the two extreme endpoints.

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
