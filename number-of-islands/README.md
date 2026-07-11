# 🏝️ Number of Islands

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

> [!IMPORTANT]
> Classic grid/graph traversal problem: count connected regions of land in a 2D grid, using flood-fill (DFS). O(rows × cols).

## What it does

- `IslandCounter.count(int[][] grid)`: counts the number of islands in a grid where `1` is land and `0` is water. Cells connect horizontally and vertically only — diagonal cells never count as the same island.
- Pure function: it never mutates the input grid. Visited state is tracked in a separate internal array, so calling `count` twice on the same grid gives the same answer both times.

## Algorithm Flow

```mermaid
flowchart TD
    Start(["count(grid)"]) --> Guard{"null or empty?"}
    Guard -->|Yes| Zero(["Return 0"])
    Guard -->|No| Scan["Scan every cell"]
    Scan --> IsLand{"Land and not visited?"}
    IsLand -->|No| Scan
    IsLand -->|Yes| NewIsland["islands++"]
    NewIsland --> Flood["flood(row, col):\nmark visited,\nrecurse up/down/left/right"]
    Flood --> Scan
    Scan --> Done(["Return islands count"])
```

## Complexity

O(rows × cols) — every cell is visited by the flood-fill at most once, regardless of how many islands exist.

## Coverage

100% line and branch coverage, enforced in CI via JaCoCo's `check` goal bound to `mvn verify`. Covers: empty/null grid, single land/water cell, multiple islands, irregular (L/T) shapes, diagonal non-connection, single row/column, a full checkerboard pattern, and that the input grid is never mutated.

## How to Run

```bash
mvn clean verify
```

---

*Part of [Lantieridev/algorithms](https://github.com/Lantieridev/algorithms)*
