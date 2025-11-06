package graph.dagsp;

import model.Edge;
import java.util.*;

public class DAGShortestPath {
    private long relaxations = 0;
    private long timeMs = 0;

    public static class Result {
        public Map<String, Integer> distances;
        public Map<String, String> parents;
        public long relaxations;
        public long timeMs;
    }

    /**
     * Computes shortest paths from source in DAG.
     * @param nodes list of nodes
     * @param edges list of edges
     * @param source starting node
     * @return Result with distances, parents, metrics
     */
    public Result computeShortestPaths(List<String> nodes, List<Edge> edges, String source) {
        Result result = new Result();
        long startTime = System.nanoTime();

        // Topological sort (DFS-based)
        List<String> topoOrder = topologicalSort(nodes, edges);

        // Initialize distances
        Map<String, Integer> dist = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        for (String node : nodes) {
            dist.put(node, Integer.MAX_VALUE / 2); // Avoid overflow
        }
        dist.put(source, 0);

        // Build adjacency list
        Map<String, List<Edge>> adj = buildAdjList(edges);

        // Relax edges in topo order
        for (String u : topoOrder) {
            if (dist.get(u) == Integer.MAX_VALUE / 2) continue; // Unreachable
            for (Edge e : adj.getOrDefault(u, new ArrayList<>())) {
                relaxations++; // Count relaxation attempt
                if (dist.get(e.to) > dist.get(u) + e.weight) {
                    dist.put(e.to, dist.get(u) + e.weight);
                    parent.put(e.to, u);
                }
            }
        }

        result.distances = dist;
        result.parents = parent;
        result.relaxations = relaxations;
        result.timeMs = (System.nanoTime() - startTime) / 1_000_000;

        return result;
    }

    /**
     * Reconstructs path from source to target using parents.
     * @param parents parent map
     * @param source start
     * @param target end
     * @return list of nodes in path
     */
    public List<String> reconstructPath(Map<String, String> parents, String source, String target) {
        List<String> path = new ArrayList<>();
        String current = target;
        while (current != null) {
            path.add(0, current);
            if (current.equals(source)) break;
            current = parents.get(current);
        }
        return path.isEmpty() || !path.get(0).equals(source) ? new ArrayList<>() : path;
    }

    private List<String> topologicalSort(List<String> nodes, List<Edge> edges) {
        Map<String, List<String>> adj = new HashMap<>();
        Map<String, Integer> inDegree = new HashMap<>();
        for (String node : nodes) {
            adj.put(node, new ArrayList<>());
            inDegree.put(node, 0);
        }
        for (Edge e : edges) {
            adj.get(e.from).add(e.to);
            inDegree.put(e.to, inDegree.get(e.to) + 1);
        }

        Queue<String> queue = new LinkedList<>();
        for (String node : nodes) {
            if (inDegree.get(node) == 0) queue.offer(node);
        }

        List<String> topo = new ArrayList<>();
        while (!queue.isEmpty()) {
            String u = queue.poll();
            topo.add(u);
            for (String v : adj.get(u)) {
                inDegree.put(v, inDegree.get(v) - 1);
                if (inDegree.get(v) == 0) queue.offer(v);
            }
        }

        if (topo.size() != nodes.size()) {
            throw new IllegalArgumentException("Graph has cycles; not a DAG");
        }
        return topo;
    }

    private Map<String, List<Edge>> buildAdjList(List<Edge> edges) {
        Map<String, List<Edge>> adj = new HashMap<>();
        for (Edge e : edges) {
            adj.computeIfAbsent(e.from, k -> new ArrayList<>()).add(e);
        }
        return adj;
    }
}