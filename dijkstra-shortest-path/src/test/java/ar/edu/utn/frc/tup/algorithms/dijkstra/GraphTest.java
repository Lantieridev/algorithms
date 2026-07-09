package ar.edu.utn.frc.tup.algorithms.dijkstra;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class GraphTest {

    @Test
    public void testAddEdge_CreatesBothNodesAndTheEdge() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 5);

        assertTrue(graph.hasNode("A"));
        assertTrue(graph.hasNode("B"));
        assertEquals(List.of(new Graph.Edge("B", 5)), graph.neighborsOf("A"));
    }

    @Test
    public void testAddEdge_IsDirected_NoImplicitReverseEdge() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 5);

        assertTrue(graph.neighborsOf("B").isEmpty());
    }

    @Test
    public void testAddEdge_NegativeWeight_ThrowsException() {
        Graph graph = new Graph();
        assertThrows(IllegalArgumentException.class, () -> graph.addEdge("A", "B", -1));
    }

    @Test
    public void testAddNode_IsolatedNode_HasNoNeighbors() {
        Graph graph = new Graph();
        graph.addNode("X");

        assertTrue(graph.hasNode("X"));
        assertTrue(graph.neighborsOf("X").isEmpty());
    }

    @Test
    public void testNeighborsOf_UnknownNode_ReturnsEmptyList() {
        Graph graph = new Graph();
        assertTrue(graph.neighborsOf("ghost").isEmpty());
    }

    @Test
    public void testNodes_ReturnsAllAddedNodes() {
        Graph graph = new Graph();
        graph.addEdge("A", "B", 1);
        graph.addEdge("B", "C", 1);

        assertEquals(Set.of("A", "B", "C"), graph.nodes());
    }
}
