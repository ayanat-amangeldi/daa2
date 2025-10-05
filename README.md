# Assignment 2 — Kadane's Algorithm (Student B, Pair 3)

## 📘 Overview
This project implements **Kadane’s Algorithm** — a linear-time solution to the maximum subarray sum problem.  
It is part of the *Algorithmic Analysis and Peer Code Review* assignment (Pair 3: Kadane vs Boyer–Moore).

---

## 🧠 Algorithm Description
Kadane’s Algorithm iterates once through the array, maintaining:
- `currentSum` — best subarray ending at current index,
- `bestSum` — best overall sum so far,
- `start` and `end` indices of the subarray.

If all elements are negative, it returns the maximum single element.  
Runs in **Θ(n)** time and uses **Θ(1)** extra space.

---

## ⚙️ Project Structure

src/main/java/algorithms/ → Kadane.java, KadaneResult.java
src/main/java/metrics/ → PerformanceTracker.java
src/main/java/cli/ → BenchmarkRunner.java
src/test/java/algorithms/ → KadaneTest.java
docs/performance-plots/ → Benchmark results (CSV, graphs)


---

## 🧪 Testing
Run all unit tests (JUnit 5):
```bash
mvn test

Covers edge cases:

Empty / single element

Mixed positive & negative

All-negative arrays

Duplicates

Randomized property test vs brute-force



Benchmarking


Build and run:

mvn -q -DskipTests package
java -cp target/assignment2-kadane-1.0-SNAPSHOT.jar cli.BenchmarkRunner



Results are stored in:

docs/performance-plots/kadane_results.csv



To test specific input sizes:

java -cp target/assignment2-kadane-1.0-SNAPSHOT.jar cli.BenchmarkRunner 100,1000,10000 5



Complexity Analysis
Case	Time	Space
Best	Θ(n)	Θ(1)
Average	Θ(n)	Θ(1)
Worst	Θ(n)	Θ(1)

📄 Files Included

Implementation — Kadane’s Algorithm with metrics

Unit Tests — JUnit 5, property-based checks

Benchmark — CSV output and performance plots

Report — docs/analysis-report.pdf

🏁 Author

Student B — Ayanat Amangeldi
Algorithm: Kadane’s Algorithm
Pair: Boyer–Moore Majority Vote (Student A)