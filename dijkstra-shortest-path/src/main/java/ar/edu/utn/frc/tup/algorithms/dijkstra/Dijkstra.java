package ar.edu.utn.frc.tup.algorithms.dijkstra;

import java.util.*;

/**
 * Dijkstra's single-source shortest path algorithm using a priority queue.
 * Time complexity: O((V + E) log V) with a binary heap.
 */
public class Dijkstra {

    public static final int UNREACHABLE = Integer.MAX_VALUE;

    /**
     * Computes the shortest distance from {@code source} to every node in the graph.
     * A node that cannot be reached from {@code source} maps to {@link #UNREACHABLE}.
     *
     * @throws IllegalArgumentException if {@code source} is not a node in the graph
     */
    public Map<String, Integer> shortestDistances(Graph graph, String source) {
        if (!graph.hasNode(source)) {
            throw new IllegalArgumentException("Unknown source node: " + source);
        }

        Map<String, Integer> distances = new HashMap<>();
        for (String node : graph.nodes()) {
            distances.put(node, UNREACHABLE);
        }
        distances.put(source, 0);

        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));
        queue.add(source);
        Set<String> visited = new HashSet<>();

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (!visited.add(current)) {
                continue;
            }

            // Every node reaching this point has a finite distance: it was only ever
            // enqueued after being assigned one (see the two queue.add(...) below).
            int currentDistance = distances.get(current);
            for (Graph.Edge edge : graph.neighborsOf(current)) {
                long candidate = (long) currentDistance + edge.weight();
                if (candidate < distances.get(edge.to())) {
                    distances.put(edge.to(), (int) candidate);
                    queue.add(edge.to());
                }
            }
        }

        return distances;
    }

    /**
     * Reconstructs the shortest path from {@code source} to {@code target} as a list
     * of nodes, or an empty list if {@code target} is unreachable.
     */
    public List<String> shortestPath(Graph graph, String source, String target) {
        if (!graph.hasNode(target)) {
            throw new IllegalArgumentException("Unknown target node: " + target);
        }

        Map<String, String> previous = new HashMap<>();
        Map<String, Integer> distances = new HashMap<>();
        for (String node : graph.nodes()) {
            distances.put(node, UNREACHABLE);
        }
        distances.put(source, 0);

        PriorityQueue<String> queue = new PriorityQueue<>(Comparator.comparingInt(distances::get));
        queue.add(source);
        Set<String> visited = new HashSet<>();

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (!visited.add(current)) {
                continue;
            }
            if (current.equals(target)) {
                break;
            }

            // Every node reaching this point has a finite distance: it was only ever
            // enqueued after being assigned one (see the two queue.add(...) below).
            int currentDistance = distances.get(current);
            for (Graph.Edge edge : graph.neighborsOf(current)) {
                long candidate = (long) currentDistance + edge.weight();
                if (candidate < distances.get(edge.to())) {
                    distances.put(edge.to(), (int) candidate);
                    previous.put(edge.to(), current);
                    queue.add(edge.to());
                }
            }
        }

        if (distances.get(target) == UNREACHABLE) {
            return List.of();
        }

        LinkedList<String> path = new LinkedList<>();
        String step = target;
        while (step != null) {
            path.addFirst(step);
            step = previous.get(step);
        }
        return path;
    }
}
