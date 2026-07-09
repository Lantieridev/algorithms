# 🗺️ Dijkstra's Shortest Path

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

> [!IMPORTANT]
> **Classic graph algorithm:** single-source shortest paths on a weighted, directed graph using a priority queue. O((V + E) log V) with a binary heap.

## What it does

- `Graph`: a weighted, directed graph backed by an adjacency list. Rejects negative weights explicitly — Dijkstra doesn't handle those correctly, so it fails fast instead of silently returning a wrong answer.
- `Dijkstra.shortestDistances(graph, source)`: distance from `source` to every reachable node (unreachable nodes map to `Dijkstra.UNREACHABLE`).
- `Dijkstra.shortestPath(graph, source, target)`: the actual node-by-node path, not just the distance.

## Complexity

O((V + E) log V) — each node is polled from the priority queue once, and each edge triggers at most one relaxation + one queue insertion.

## Coverage

100% line and branch coverage, enforced in CI via JaCoCo's `check` goal bound to `mvn verify`. Includes edge cases: isolated nodes, unreachable nodes, self-loops, parallel edges where the second attempt doesn't improve on the first, and stale priority-queue entries from nodes relaxed more than once.

## How to Run

```powershell
mvn clean verify
```

---

*Part of [Lantieridev/algorithms](https://github.com/Lantieridev/algorithms)*
