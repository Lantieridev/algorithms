package ar.edu.utn.frc.tup.algorithms.dijkstra;

import java.util.*;

/**
 * Simple weighted, directed graph backed by an adjacency list.
 * Weights must be non-negative — Dijkstra's algorithm does not
 * produce correct results with negative edge weights.
 */
public class Graph {

    private final Map<String, List<Edge>> adjacency = new HashMap<>();

    public record Edge(String to, int weight) {
    }

    public void addNode(String node) {
        adjacency.putIfAbsent(node, new ArrayList<>());
    }

    public void addEdge(String from, String to, int weight) {
        if (weight < 0) {
            throw new IllegalArgumentException("Dijkstra's algorithm does not support negative weights: " + weight);
        }
        addNode(from);
        addNode(to);
        adjacency.get(from).add(new Edge(to, weight));
    }

    public List<Edge> neighborsOf(String node) {
        return adjacency.getOrDefault(node, List.of());
    }

    public Set<String> nodes() {
        return adjacency.keySet();
    }

    public boolean hasNode(String node) {
        return adjacency.containsKey(node);
    }
}
