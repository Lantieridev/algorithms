<p align="center">
  <img src="docs/images/cover.png" alt="Algorithms: a chessboard showing the attacks of a queen" width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=flat-square&labelColor=ece6d6&logo=openjdk" alt="Java">
  <img src="https://img.shields.io/badge/Maven-3.9-blue?style=flat-square&labelColor=ece6d6&logo=apache-maven" alt="Maven">
  <img src="https://img.shields.io/badge/License-MIT-green?style=flat-square&labelColor=ece6d6" alt="License">
  <img src="https://img.shields.io/github/actions/workflow/status/Lantieridev/algorithms/ci.yml?style=flat-square&labelColor=ece6d6" alt="Build">
</p>

<p align="center">
  <a href="#modules">Modules</a> ·
  <a href="#why-this-repo-exists">Why this repo exists</a>
</p>

---

A growing collection of classic algorithms and DSA challenges, each self-contained with its own build, tests, and **100% line + branch coverage enforced in CI** (JaCoCo `check` bound to `mvn verify` — a coverage regression fails the build, not just gets reported).

## Modules

### Graphs & Grids

| Algorithm | Pattern | What it solves | Complexity | Tests |
|---|---|---|---|---|
| [`dijkstra-shortest-path`](./dijkstra-shortest-path) | Shortest Path / Priority Queue | Single-source shortest path on a weighted directed graph | O((V+E) log V) | 100% coverage |
| [`number-of-islands`](./number-of-islands) | Flood-Fill / DFS | Count connected land regions in a 2D grid via flood-fill | O(rows × cols) | 100% coverage |

### Sliding Window & Arrays

| Algorithm | Pattern | What it solves | Complexity | Tests |
|---|---|---|---|---|
| [`max-score-window`](./max-score-window) | Sliding Window | Find the max-scoring contiguous window under ordering/rotation/weight constraints | O(n) | 100% coverage |

### Geometry & Ray Casting

| Algorithm | Pattern | What it solves | Complexity | Tests |
|---|---|---|---|---|
| [`queens-attack`](./queens-attack) | Ray Clamping | Count squares a queen can attack on an n×n board with k obstacles, in 8 directions | O(k) | 100% coverage |

Each module has its own `README.md` with build/run instructions — `cd <module> && mvn clean install`.

## Why this repo exists

Consolidates standalone algorithm/DSA exercises that don't belong in [`games`](https://github.com/Lantieridev/games) (they're computational challenges, not playable games) — keeps the profile from accumulating one-off single-purpose repos as more algorithms get added over time.

---

*Maintained by [Martin Lantieri](https://github.com/Lantieridev)*
