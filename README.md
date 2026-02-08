# Assignment 1 

## Overview
This project implements a single Java class `Generator` that:
- Generates random doubles in range [0,1) using:
  1) `java.util.Random`
  2) `Math.random()`
  3) `java.util.concurrent.ThreadLocalRandom`
- Computes descriptive statistics:
  - n, mean, sample standard deviation, min, max
- Prints results in a tabular format
- Runs 3 different sample sizes × 3 generators = 9 results

## Files
- `Generator.java` 

## How to Run
```bash
javac Generator.java
java Generator