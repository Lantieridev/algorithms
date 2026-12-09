package ar.edu.utn.frc.tup.algorithms.kruskal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Computes a Minimum Spanning Tree (MST) using Kruskal's algorithm and Union-Find.
 * Time complexity: O(E log E).
 */
public class KruskalMst {

    /**
     * Returns the edges of a Minimum Spanning Tree for {@code vertexCount} vertices (0..n-1).
     *
     * @throws IllegalArgumentException if {@code vertexCount < 0}, {@code edges == null},
     *                                  or the graph is disconnected when {@code vertexCount > 1}
     */
    public List<Edge> minimumSpanningTree(int vertexCount, List<Edge> edges) {
        if (vertexCount < 0 || edges == null) {
            throw new IllegalArgumentException("Invalid graph input");
        }
        if (vertexCount <= 1) {
            return List.of();
        }
        List<Edge> sorted = new ArrayList<>(edges);
        Collections.sort(sorted);

        UnionFind uf = new UnionFind(vertexCount);
        List<Edge> mst = new ArrayList<>();
        for (Edge edge : sorted) {
            if (uf.union(edge.u(), edge.v())) {
                mst.add(edge);
                if (mst.size() == vertexCount - 1) {
                    break;
                }
            }
        }
        if (mst.size() != vertexCount - 1) {
            throw new IllegalArgumentException("Graph is disconnected; MST does not exist");
        }
        return mst;
    }
}
