# Virtual Memory Simulator

A Java-based console application that simulates virtual memory management and demonstrates how different page replacement algorithms work.

The project focuses on **Demand Paging** and **Page Replacement Algorithms**, allowing users to simulate memory access patterns and analyze the performance of different replacement strategies.

## Features

- Simulate page references using a configurable reference string.
- Specify the number of available memory frames.
- Implement multiple page replacement algorithms:
  - FIFO (First-In, First-Out)
  - LRU (Least Recently Used)
  - Optimal Page Replacement
- Track Page Hits and Page Faults.
- Calculate Hit Ratio and Fault Ratio.
- Display the memory state after each page reference.
- Run multiple simulations without restarting the application.

## Project Structure

```text
VirtualMemorySimulator/
│
├── src/
│   ├── Main.java
│   │
│   ├── algorithms/
│   │   ├── PageReplacement.java
│   │   ├── FIFO.java
│   │   ├── LRU.java
│   │   └── Optimal.java
│   │
│   ├── models/
│   │   ├── SimulationStep.java
│   │   └── SimulationResult.java
│   │
│   └── services/
│       ├── MemorySimulator.java
│       └── ConsolePrinter.java
│
└── README.md
```

## Implemented Algorithms

### 1. FIFO (First-In, First-Out)

Replaces the page that has been in memory for the longest time.

The algorithm uses the page loading time to determine which page should be removed.

### 2. LRU (Least Recently Used)

Replaces the page that has not been accessed for the longest period of time.

The algorithm tracks the last access time of each page.

### 3. Optimal Page Replacement

Replaces the page whose next use is farthest in the future.

If a page will never be referenced again, it is selected as a replacement candidate.

Optimal provides a theoretical benchmark for comparing the performance of other page replacement algorithms.

## Getting Started

### Prerequisites

- Java Development Kit (JDK 21 or later recommended).
- Any Java IDE or a terminal with Java compiler support.

### Running the Application

1. Clone the repository:

```bash
git clone <repository-url>
```

2. Navigate to the project directory:

```bash
cd VirtualMemorySimulator
```

3. Compile the source files:

```bash
javac -d out src/Main.java src/algorithms/*.java src/models/*.java src/services/*.java
```

4. Run the application:

```bash
java -cp out Main
```

## How to Use

When the application starts, the main menu appears:

```text
========== Virtual Memory Simulator ==========
1. Run Simulation
2. Exit
```

Select **Run Simulation** to start a new simulation.

You will be asked to provide:

1. **Reference String:** A sequence of page numbers separated by spaces.
2. **Number of Frames:** The number of available physical memory frames.
3. **Page Replacement Algorithm:** Choose FIFO, LRU, or Optimal.

### Example Input

```text
Reference String:
7 0 1 2 0 3 0 4 2 3 0 3 2

Number of Frames:
3

Algorithm:
1. FIFO
```

### Example Output

```text
Algorithm: FIFO

Reference       Frames          Result
7               [7]             Fault
0               [7, 0]          Fault
1               [7, 0, 1]       Fault
2               [0, 1, 2]       Fault
0               [0, 1, 2]       Hit

========== Simulation Results ==========
Total References: 13
Page Hits: ...
Page Faults: ...
Hit Ratio: ...
Fault Ratio: ...
```

*Note: The output above illustrates the format; actual statistics depend on the selected algorithm and input.*

## Performance Metrics

The simulator calculates the following metrics:

**Page Hits:** Number of references to pages already loaded in memory.

**Page Faults:** Number of references to pages that are not currently loaded in memory.

**Hit Ratio:**

```text
Hit Ratio = (Page Hits / Total References) * 100
```

**Fault Ratio:**

```text
Fault Ratio = (Page Faults / Total References) * 100
```

## Design Overview

The project follows a modular design that separates algorithm logic, simulation management, data models, and output presentation.

| Component | Responsibility |
|---|---|
| `PageReplacement` | Defines the common interface for page replacement algorithms. |
| `FIFO`, `LRU`, `Optimal` | Implement individual page replacement strategies. |
| `MemorySimulator` | Manages memory frames and executes the simulation. |
| `SimulationStep` | Stores the memory state and result of each reference. |
| `SimulationResult` | Stores the final simulation statistics and steps. |
| `ConsolePrinter` | Displays simulation results in the console. |
| `Main` | Handles user interaction and application flow. |

## Learning Objectives

This project demonstrates practical concepts from Operating Systems, including:

- Virtual Memory Management.
- Demand Paging.
- Page Hits and Page Faults.
- Page Replacement Strategies.
- Memory Frame Management.
- Performance Evaluation and Algorithm Comparison.

## Future Improvements

Potential extensions include:

- Adding more page replacement algorithms.
- Comparing multiple algorithms using the same reference string.
- Implementing Thrashing Detection.
- Improving input validation and error handling.
- Exporting simulation results to CSV.

## License

This project is intended for educational purposes.