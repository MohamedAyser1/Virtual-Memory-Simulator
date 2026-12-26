# Virtual Memory Simulator

![Java](https://img.shields.io/badge/Java-14%2B-orange) ![Interface](https://img.shields.io/badge/Interface-Console-blue)

A Java console app that shows, reference by reference, how **FIFO**, **LRU** and **Optimal** page replacement behave under demand paging.

## Features

- Three page replacement algorithms: FIFO, LRU and Optimal
- Custom reference string and number of frames
- Frame contents and Hit/Fault status after every reference
- Summary with page hits, page faults, hit ratio and fault ratio
- Multiple runs in one session
- No external dependencies

## Quick Start

Requires **JDK 14 or later**.

```bash
git clone https://github.com/MohamedAyser1/Virtual-Memory-Simulator.git
cd Virtual-Memory-Simulator
javac -d out -sourcepath src src/Main.java
java -cp out Main
```

## Example

Input: reference string `7 0 1 2 0 3 0 4 2 3 0 3 2`, **3 frames**, FIFO.

```text
Algorithm: FIFO Algorithm

Reference   Frames      Result
7           [7]         Fault
0           [7, 0]      Fault
1           [7, 0, 1]   Fault
2           [0, 1, 2]   Fault
0           [0, 1, 2]   Hit
3           [1, 2, 3]   Fault
0           [2, 3, 0]   Fault
4           [3, 0, 4]   Fault
2           [0, 4, 2]   Fault
3           [4, 2, 3]   Fault
0           [2, 3, 0]   Fault
3           [2, 3, 0]   Hit
2           [2, 3, 0]   Hit

========== Simulation Results ==========
Total References: 13
Page Hits: 3
Page Faults: 10
Hit Ratio: 23.08%
Fault Ratio: 76.92%
```

## Algorithm Comparison

Same input and frame count:

| Algorithm | Evicts the page that... | Hits | Faults | Hit Ratio |
|---|---|:-:|:-:|:-:|
| FIFO | was loaded first | 3 | 10 | 23.08% |
| LRU | was used least recently | 4 | 9 | 30.77% |
| Optimal | is needed farthest in the future | 6 | 7 | 46.15% |

Optimal needs to know future references, so it serves as a theoretical benchmark rather than a practical policy.

## Project Structure

```text
src/
├── Main.java                  # Menu and user input
├── algorithms/
│   ├── PageReplacement.java   # Common interface
│   ├── FIFO.java
│   ├── LRU.java
│   └── Optimal.java
├── models/
│   ├── SimulationStep.java    # State after one reference
│   └── SimulationResult.java  # Totals and ratios
└── services/
    ├── MemorySimulator.java   # Simulation engine
    ├── ConsolePrinter.java    # Output formatting
    └── ThrashingDetector.java # Placeholder (not implemented yet)
```

## Adding an Algorithm

1. Implement `PageReplacement` (`getName` and `selectVictim`).
2. Add it to the menu in `Main.selectAlgorithm()`.
