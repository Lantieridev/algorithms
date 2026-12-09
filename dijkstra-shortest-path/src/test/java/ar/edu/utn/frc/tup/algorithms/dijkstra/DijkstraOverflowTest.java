package ar.edu.utn.frc.tup.algorithms.dijkstra;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DijkstraOverflowTest {

    @Test
    void doesNotOverflowWhenSumExceedsIntegerMaxValue() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", Integer.MAX_VALUE - 10);
        graph.addEdge("B", "C", 20);
        graph.addEdge("A", "C", 100);

        Dijkstra dijkstra = new Dijkstra();
        Map<String, Integer> distances = dijkstra.shortestDistances(graph, "A");
        assertEquals(100, distances.get("C"));

        List<String> path = dijkstra.shortestPath(graph, "A", "C");
        assertEquals(List.of("A", "C"), path);
    }
}
