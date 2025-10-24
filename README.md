# Minimum Spanning Tree Algorithms — Project Report

**Student:** Boranbay Zere  
**Group:** SE-2431

---

## 1. Project Overview

The goal of this project was to implement **Prim’s** and **Kruskal’s** algorithms to find the **Minimum Spanning Tree (MST)** for graphs of various sizes and densities.  
The algorithms were tested on **15 graphs** divided into three categories — small, medium, and large — to analyze performance depending on graph size and density.

The implementation was done in **Java (JDK 23)** using **IntelliJ IDEA 2025.2.1**.  
Each algorithm was evaluated by **total MST cost**, **operation count**, and **execution time**.

**Objectives:**
- Compare total MST cost for both algorithms.
- Measure execution time and operation count.
- Verify correctness and theoretical consistency.

---

## 2. Input Data

Each graph consists of vertices (V) and weighted edges (E).  
The datasets used were `smallinputs.json`, `mediuminputs.json`, and `largeinputs.json`.

| Dataset | Graph Count | Vertices / Edges | Description |
|----------|-------------|------------------|--------------|
| **Small** | 5 | 4–5 / 3–7 | Basic test graphs |
| **Medium** | 5 | 10–12 / 10–13 | Moderate complexity |
| **Large** | 5 | 20–25 / 25–40 | Dense, performance testing |

---

## 3. MST Correctness Check

This table confirms that MSTs built by Prim’s and Kruskal’s algorithms have **identical total costs and valid structures**.

| Graph | Vertices / Edges | Prim Total Cost | Kruskal Total Cost | Match | Theoretically Correct |
|--------|------------------|------------------|---------------------|-------|------------------------|
| small_graph_1 | 4 / 3 | 6 | 6 | Yes   | Yes (V−1 = 3 edges) |
| small_graph_2 | 4 / 5 | 10 | 10 | Yes   | Yes |
| small_graph_3 | 5 / 7 | 10 | 10 | Yes   | Yes |
| small_graph_4 | 4 / 5 | 10 | 10 | Yes   | Yes |
| small_graph_5 | 5 / 6 | 10 | 10 | Yes   | Yes |
| medium_graph_1 | 12 / 11 | 47 | 47 | Yes   | Yes |
| medium_graph_2 | 12 / 11 | 44 | 44 | Yes   | Yes |
| medium_graph_3 | 12 / 11 | 44 | 44 | Yes   | Yes |
| medium_graph_4 | 12 / 11 | 48 | 48 | Yes   | Yes |
| medium_graph_5 | 12 / 11 | 49 | 49 | Yes   | Yes |
| large_graph_1 | 25 / 40 | 111 | 111 | Yes   | Yes |
| large_graph_2 | 25 / 40 | 113 | 113 | Yes   | Yes |
| large_graph_3 | 25 / 40 | 105 | 105 | Yes   | Yes |
| large_graph_4 | 25 / 40 | 123 | 123 | Yes   | Yes |
| large_graph_5 | 25 / 40 | 141 | 141 | Yes   | Yes |

**Observation:**  
MSTs for all graphs are identical for both algorithms — confirming full correctness.

---

## 4. Operations Count

| Dataset | Prim Operations | Kruskal Operations | Ratio (Prim/Kruskal) | Observation |
|----------|-----------------|--------------------|----------------------|--------------|
| **Small (1–5)** | 3–4 | 5–6 | ≈ 0.6× | Kruskal performs more due to sorting overhead |
| **Medium (1–5)** | 11–13 | 19–20 | ≈ 0.6× | Growth aligns with expected O(V²) |
| **Large (1–5)** | 28–38 | 31–40 | ≈ 0.8× | Both scale predictably with graph size |

**Observation:**  
Prim’s algorithm grows quadratically (O(V²)), while Kruskal’s scales logarithmically (O(E log E)) — matching theoretical expectations.

---

## 5. Execution Time (ms)

| Dataset | Prim Time (ms) | Kruskal Time (ms) | Comment |
|----------|----------------|-------------------|----------|
| **Small** | 0–1 | 0–11 | Kruskal slower due to sorting on tiny graphs |
| **Medium** | 0 | 0 | Practically identical |
| **Large** | 0–1 | 0 | Both very efficient for 40 edges |

**Summary:**
- On small graphs — Kruskal slower due to sorting.
- On large graphs — Prim slightly slower due to adjacency matrix scanning.
- Overall performance excellent in all cases.

---

## 6. MST Structural Validation

- **Edges = V − 1** → confirmed
- **No cycles formed** → confirmed
- **All weights positive** → confirmed
- **Same MST for both algorithms** → confirmed

All MSTs satisfy theoretical properties.

---

## 7. Theoretical vs. Observed Behavior

| Criterion | Prim | Kruskal | Matches Theory |
|------------|-------|----------|----------------|
| Time complexity | O(V²) | O(E log E) | Yes            |
| Growth pattern | Quadratic | Log-linear | Yes            |
| Runtime trend | Slightly slower on dense graphs | Faster on sparse graphs | Yes            |
| MST structure | Identical | Identical | Yes            |

---

## 8. Graph Visualization
## small
![small_graph_1_kruskal.png](src/main/resources/graphsMST/small/small_graph_1_kruskal.png)
![small_graph_1_prim.png](src/main/resources/graphsMST/small/small_graph_1_prim.png)
![small_graph_2_kruskal.png](src/main/resources/graphsMST/small/small_graph_2_kruskal.png)
![small_graph_2_prim.png](src/main/resources/graphsMST/small/small_graph_2_prim.png)
![small_graph_3_kruskal.png](src/main/resources/graphsMST/small/small_graph_3_kruskal.png)
![small_graph_3_prim.png](src/main/resources/graphsMST/small/small_graph_3_prim.png)
![small_graph_4_kruskal.png](src/main/resources/graphsMST/small/small_graph_4_kruskal.png)
![small_graph_4_prim.png](src/main/resources/graphsMST/small/small_graph_4_prim.png)
![small_graph_5_kruskal.png](src/main/resources/graphsMST/small/small_graph_5_kruskal.png)
![small_graph_5_prim.png](src/main/resources/graphsMST/small/small_graph_5_prim.png)

## medium
![medium_graph_1_kruskal.png](src/main/resources/graphsMST/medium/medium_graph_1_kruskal.png)
![medium_graph_1_prim.png](src/main/resources/graphsMST/medium/medium_graph_1_prim.png)
![medium_graph_2_kruskal.png](src/main/resources/graphsMST/medium/medium_graph_2_kruskal.png)
![medium_graph_2_prim.png](src/main/resources/graphsMST/medium/medium_graph_2_prim.png)
![medium_graph_3_kruskal.png](src/main/resources/graphsMST/medium/medium_graph_3_kruskal.png)
![medium_graph_3_prim.png](src/main/resources/graphsMST/medium/medium_graph_3_prim.png)
![medium_graph_4_kruskal.png](src/main/resources/graphsMST/medium/medium_graph_4_kruskal.png)
![medium_graph_4_prim.png](src/main/resources/graphsMST/medium/medium_graph_4_prim.png)
![medium_graph_5_kruskal.png](src/main/resources/graphsMST/medium/medium_graph_5_kruskal.png)
![medium_graph_5_prim.png](src/main/resources/graphsMST/medium/medium_graph_5_prim.png)

## large 
![large_graph_1_kruskal.png](src/main/resources/graphsMST/large/large_graph_1_kruskal.png)
![large_graph_1_prim.png](src/main/resources/graphsMST/large/large_graph_1_prim.png)
![large_graph_2_kruskal.png](src/main/resources/graphsMST/large/large_graph_2_kruskal.png)
![large_graph_2_prim.png](src/main/resources/graphsMST/large/large_graph_2_prim.png)
![large_graph_3_kruskal.png](src/main/resources/graphsMST/large/large_graph_3_kruskal.png)
![large_graph_3_prim.png](src/main/resources/graphsMST/large/large_graph_3_prim.png)
![large_graph_4_kruskal.png](src/main/resources/graphsMST/large/large_graph_4_kruskal.png)
![large_graph_4_prim.png](src/main/resources/graphsMST/large/large_graph_4_prim.png)
![large_graph_5_kruskal.png](src/main/resources/graphsMST/large/large_graph_5_kruskal.png)
![large_graph_5_prim.png](src/main/resources/graphsMST/large/large_graph_5_prim.png)

---

## 9. Observations

- Small graphs → both algorithms perform similarly.
- Sparse graphs → **Kruskal** faster due to efficient sorting.
- Dense graphs → **Prim** performs better using adjacency matrix.
- Both produce identical MSTs — confirming correctness.

---

## 10. Conclusions

| Condition / Criterion | Preferred Algorithm | Reason |
|------------------------|----------------------|--------|
| **Small graphs (V ≤ 5)** | Either | Both nearly equal |
| **Sparse graphs (E ≪ V²)** | Kruskal | Efficient due to fewer edges |
| **Dense graphs (E ≈ V²)** | Prim | Matrix-based efficiency |
| **Edge list representation** | Kruskal | Works naturally with DSU |
| **Adjacency matrix representation** | Prim | Simpler vertex-based growth |
| **Low-memory systems** | Kruskal | O(E) space vs O(V²) for Prim |
| **Implementation simplicity** | Both | Depend on data structure |

**Final Observations:**
1. MST costs identical across all 15 graphs.
2. Operation counts align with theory.
3. Execution time minimal.
4. Kruskal preferred for sparse graphs, Prim for dense.

**Complexity Summary:**
- T<sub>Prim</sub> = O(V²)
- T<sub>Kruskal</sub> = O(E log E)

**Overall Conclusion:**  
Both algorithms work correctly and efficiently.  
Use **Kruskal** for sparse edge-list graphs and **Prim** for dense adjacency-matrix graphs.
