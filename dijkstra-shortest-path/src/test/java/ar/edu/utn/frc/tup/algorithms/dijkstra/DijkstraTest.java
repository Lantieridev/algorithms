package ar.edu.utn.frc.tup.algorithms.dijkstra;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class DijkstraTest {

    private Dijkstra dijkstra;

    @BeforeEach
    public void setup() {
        dijkstra = new Dijkstra();
    }

    @Test
    public void testShortestDistances_SingleIsolatedNode_DistanceToItselfIsZero() {
        Graph graph = new Graph();
        graph.addNode("A");

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        assertEquals(0, distances.get("A"));
    }

    @Test
    public void testShortestDistances_DirectEdge() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 5);

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        assertEquals(0, distances.get("A"));
        assertEquals(5, distances.get("B"));
    }

    @Test
    public void testShortestDistances_PicksShorterOfTwoPaths() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 10);
        graph.addEdge("A", "C", 2);
        graph.addEdge("C", "B", 3);

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        // A->C->B (2+3=5) beats the direct A->B (10)
        assertEquals(5, distances.get("B"));
    }

    @Test
    public void testShortestDistances_UnreachableNode_IsMarkedUnreachable() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addNode("isolated");

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        assertEquals(Dijkstra.UNREACHABLE, distances.get("isolated"));
    }

    @Test
    public void testShortestDistances_SelfLoop_DoesNotBreakAlgorithm() {
        Graph graph = new Graph();
        graph.addEdge("A", "A", 1);
        graph.addEdge("A", "B", 4);

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        assertEquals(0, distances.get("A"));
        assertEquals(4, distances.get("B"));
    }

    @Test
    public void testShortestDistances_UnknownSource_ThrowsException() {
        Graph graph = new Graph();
        graph.addNode("A");

        assertThrows(IllegalArgumentException.class, () -> dijkstra.shortestDistances(graph, "ghost"));
    }

    @Test
    public void testShortestDistances_LargerGraph_ClassicExample() {
        // Classic 5-node example with a well-known expected result
        Graph graph = new Graph();
        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 1);
        graph.addEdge("C", "B", 2);
        graph.addEdge("B", "D", 1);
        graph.addEdge("C", "D", 5);
        graph.addEdge("D", "E", 3);

        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");

        assertEquals(0, distances.get("A"));
        assertEquals(3, distances.get("B")); // A->C->B = 1+2
        assertEquals(1, distances.get("C")); // A->C
        assertEquals(4, distances.get("D")); // A->C->B->D = 1+2+1
        assertEquals(7, distances.get("E")); // ...->D->E = 4+3
    }

    @Test
    public void testShortestPath_ReturnsFullPathInOrder() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 10);
        graph.addEdge("A", "C", 2);
        graph.addEdge("C", "B", 3);

        List<String> path = dijkstra.shortestPath(graph, "A", "B");

        assertEquals(List.of("A", "C", "B"), path);
    }

    @Test
    public void testShortestPath_SourceEqualsTarget_ReturnsSingleNode() {
        Graph graph = new Graph();
        graph.addNode("A");

        List<String> path = dijkstra.shortestPath(graph, "A", "A");

        assertEquals(List.of("A"), path);
    }

    @Test
    public void testShortestPath_UnreachableTarget_ReturnsEmptyList() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addNode("isolated");

        List<String> path = dijkstra.shortestPath(graph, "A", "isolated");

        assertTrue(path.isEmpty());
    }

    @Test
    public void testShortestPath_StaleQueueEntryFromARelaxedNode_IsSkipped() {
        // B gets enqueued twice (once via A->B=10, once via the cheaper A->C->B=3):
        // the stale, already-visited queue entry must be skipped via the visited-set
        // check, not reprocessed, before the algorithm reaches the target D.
        Graph graph = new Graph();
        graph.addEdge("A", "B", 10);
        graph.addEdge("A", "C", 1);
        graph.addEdge("C", "B", 2);
        graph.addEdge("B", "D", 1);

        List<String> path = dijkstra.shortestPath(graph, "A", "D");

        assertEquals(List.of("A", "C", "B", "D"), path);
    }

    @Test
    public void testShortestPath_WorseParallelEdge_DoesNotOverwriteBetterDistance() {
        // A has two edges to B: a cheap one processed first, then a costlier one.
        // The second relaxation attempt must fail (not improve on the first).
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("A", "B", 5);
        graph.addEdge("A", "C", 3);

        List<String> path = dijkstra.shortestPath(graph, "A", "C");

        assertEquals(List.of("A", "C"), path);
    }

    @Test
    public void testShortestPath_UnknownTarget_ThrowsException() {
        Graph graph = new Graph();
        graph.addNode("A");

        assertThrows(IllegalArgumentException.class, () -> dijkstra.shortestPath(graph, "A", "ghost"));
    }
}
