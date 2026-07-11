# 🪟 Max Score Window

![Java](https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=for-the-badge&logo=apache-maven)
![License](https://img.shields.io/badge/License-MIT-green?style=for-the-badge)

> [!IMPORTANT]
> Constrained sliding-window optimization: find the contiguous window (length 3–5) that maximizes a score, subject to ordering, rotation, and weight-cap rules — plus two conditional bonuses.

## What it does

Given a sequence of signals — each with an `id`, a `tag` (a letter), a `direction` (`NORTH`/`EAST`/`SOUTH`/`WEST`), and a `weight` — find the contiguous window of length 3 to 5 with the highest score, where a window is only valid if:

1. **Length** is between 3 and 5 (inclusive).
2. **Tags strictly increase** alphabetically within the window, with no repeats.
3. **Directions rotate clockwise** one step at a time: `NORTH → EAST → SOUTH → WEST → NORTH`.
4. **Total weight** does not exceed a given cap.

Score = sum of weights, plus:
- **+5** if the tags are consecutive letters with no gaps (e.g. `D, E, F, G`).
- **+3** if the last signal's weight is strictly greater than every other weight in the window (a "closing peak").

Bonuses stack — a window can earn both, one, or neither.

## Algorithm Flow

```mermaid
flowchart TD
    Start(["findBest(signals)"]) --> Guard{"null or fewer than 3?"}
    Guard -->|Yes| None(["Return WindowResult.none()"])
    Guard -->|No| Lengths["For length in 3..5"]
    Lengths --> Slide["For each start position"]
    Slide --> Valid{"Tags increasing +\nrotation valid +\nweight <= cap?"}
    Valid -->|No| Slide
    Valid -->|Yes| Score["Compute base + bonuses"]
    Score --> Better{"Better than current best?"}
    Better -->|Yes| Keep["Keep as best"]
    Better -->|No| Slide
    Keep --> Slide
    Slide --> Lengths
    Lengths --> Done(["Return best WindowResult"])
```

## Complexity

O(n) despite the nested loop — the window length is bounded to a constant range (3–5), so each of the three lengths still does a single linear pass over the input. It only *looks* like O(n²) at first glance.

## Coverage

100% line and branch coverage, enforced in CI via JaCoCo's `check` goal bound to `mvn verify`. Covers: null/short input, no window satisfying the rotation rule, every window exceeding the weight cap, non-increasing tags being skipped, all four bonus combinations, windows up to length 5, and picking the true best score among several valid candidates.

## How to Run

```bash
mvn clean verify
```

---

*Part of [Lantieridev/algorithms](https://github.com/Lantieridev/algorithms)*
