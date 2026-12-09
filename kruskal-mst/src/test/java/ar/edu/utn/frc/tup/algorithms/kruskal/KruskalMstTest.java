package ar.edu.utn.frc.tup.algorithms.kruskal;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KruskalMstTest {

    @Test
    void computesMinimumSpanningTreeWeightAndEdges() {
        KruskalMst kruskal = new KruskalMst();
        List<Edge> edges = List.of(
                new Edge(0, 1, 4),
                new Edge(0, 2, 1),
                new Edge(1, 2, 2),
                new Edge(1, 3, 5),
                new Edge(2, 3, 8),
                new Edge(2, 4, 10),
                new Edge(3, 4, 2)
        );
        List<Edge> mst = kruskal.minimumSpanningTree(5, edges);
        assertEquals(4, mst.size());
        int totalWeight = mst.stream().mapToInt(Edge::weight).sum();
        assertEquals(10, totalWeight);
    }

    @Test
    void handlesZeroOrSingleVertex() {
        KruskalMst kruskal = new KruskalMst();
        assertTrue(kruskal.minimumSpanningTree(0, List.of()).isEmpty());
        assertTrue(kruskal.minimumSpanningTree(1, List.of()).isEmpty());
    }

    @Test
    void rejectsDisconnectedOrInvalidInputs() {
        KruskalMst kruskal = new KruskalMst();
        assertThrows(IllegalArgumentException.class, () -> kruskal.minimumSpanningTree(-1, List.of()));
        assertThrows(IllegalArgumentException.class, () -> kruskal.minimumSpanningTree(2, null));
        assertThrows(IllegalArgumentException.class, () -> kruskal.minimumSpanningTree(3, List.of(new Edge(0, 1, 1))));
        assertThrows(IllegalArgumentException.class, () -> new UnionFind(-1));
    }

    @Test
    void unionFindCoversRankAndCycleBranches() {
        UnionFind uf = new UnionFind(4);
        assertTrue(uf.union(0, 1));   // rank[0] becomes 1
        assertFalse(uf.union(0, 1));  // already connected
        assertTrue(uf.union(2, 3));   // rank[2] becomes 1
        assertTrue(uf.union(1, 3));   // equal rank -> rank[0] becomes 2
        // Connect a singleton to a deeper tree (rank[0] > rank[singleton])
        UnionFind uf2 = new UnionFind(3);
        assertTrue(uf2.union(0, 1));  // rank[0]=1, rank[1]=0
        assertTrue(uf2.union(2, 0));  // rank[2] < rank[0] -> parent[2]=0
        assertEquals(uf2.find(2), uf2.find(1));

        UnionFind uf3 = new UnionFind(3);
        assertTrue(uf3.union(0, 1));  // rank[0]=1, rank[1]=0
        assertTrue(uf3.union(0, 2));  // rank[0] > rank[2] -> parent[2]=0
        assertEquals(uf3.find(2), uf3.find(1));
    }
}
