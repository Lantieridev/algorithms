# 📐 Algorithms

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)
![Build](https://img.shields.io/github/actions/workflow/status/Lantieridev/algorithms/ci.yml?style=for-the-badge)

A growing collection of classic algorithms and DSA challenges, each self-contained with its own build, tests, and **100% line + branch coverage enforced in CI** (JaCoCo `check` bound to `mvn verify` — a coverage regression fails the build, not just gets reported).

## Modules

| Algorithm | What it solves | Complexity | Tests |
|---|---|---|---|
| [`queens-attack`](./queens-attack) | Count squares a queen can attack on an n×n board with k obstacles, in 8 directions | O(k) | 100% coverage |
| [`dijkstra-shortest-path`](./dijkstra-shortest-path) | Single-source shortest path on a weighted directed graph | O((V+E) log V) | 100% coverage |
| [`number-of-islands`](./number-of-islands) | Count connected land regions in a 2D grid via flood-fill | O(rows × cols) | 100% coverage |
| [`max-score-window`](./max-score-window) | Find the max-scoring contiguous window under ordering/rotation/weight constraints | O(n) | 100% coverage |

Each module has its own `README.md` with build/run instructions — `cd <module> && mvn clean install`.

## Why this repo exists

Consolidates standalone algorithm/DSA exercises that don't belong in [`games`](https://github.com/Lantieridev/games) (they're computational challenges, not playable games) — keeps the profile from accumulating one-off single-purpose repos as more algorithms get added over time.

---

*Maintained by [Martin Lantieri](https://github.com/Lantieridev)*
