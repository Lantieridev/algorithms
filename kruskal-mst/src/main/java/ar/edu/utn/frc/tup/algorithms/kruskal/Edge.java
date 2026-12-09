package ar.edu.utn.frc.tup.algorithms.kruskal;

import java.util.Comparator;

/**
 * Weighted undirected graph edge for Kruskal's MST algorithm.
 */
public record Edge(int u, int v, int weight) implements Comparable<Edge> {
    @Override
    public int compareTo(Edge other) {
        return Comparator.comparingInt(Edge::weight)
                .thenComparingInt(Edge::u)
                .thenComparingInt(Edge::v)
                .compare(this, other);
    }
}
