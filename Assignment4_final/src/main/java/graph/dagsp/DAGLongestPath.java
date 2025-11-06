package graph.dagsp;

import model.Edge;
import java.util.*;


public class DAGLongestPath {
    private long relaxations = 0;
    private long timeMs = 0;

    public static class Result {
        public Map<String, Integer> distances;
        public Map<String, String> parents;
        public long relaxations;
        public long timeMs;
    }

    /**
     * Computes longest paths from source in DAG.
     * @param nodes list of nodes
     * @param edges list of edges
     * @param source starting node
     * @return Result with distances (longest), parents, metrics
     */
    public Result computeLongestPaths(List<String> nodes, List<Edge> edges, String source) {
        Result result = new Result();
        long startTime = System.nanoTime();

        // Negate weights for longest path
        List<Edge> negatedEdges = new ArrayList<>();
        for (Edge e : edges) {
            negatedEdges.add(new Edge(e.from, e.to, -e.weight));
        }

        // Use ShortestPath on negated graph
        DAGShortestPath sp = new DAGShortestPath();
        DAGShortestPath.Result spRes = sp.computeShortestPaths(nodes, negatedEdges, source);

        // Negate distances back
        Map<String, Integer> dist = new HashMap<>();
        for (Map.Entry<String, Integer> entry : spRes.distances.entrySet()) {
            dist.put(entry.getKey(), entry.getValue() == Integer.MAX_VALUE / 2 ? Integer.MIN_VALUE / 2 : -entry.getValue());
        }

        result.distances = dist;
        result.parents = spRes.parents;
        result.relaxations = spRes.relaxations;
        result.timeMs = (System.nanoTime() - startTime) / 1_000_000;

        return result;
    }

    /**
     * Reconstructs critical path from source to target.
     * @param parents parent map
     * @param source start
     * @param target end
     * @return list of nodes in path
     */
    public List<String> reconstructPath(Map<String, String> parents, String source, String target) {
        DAGShortestPath sp = new DAGShortestPath();
        return sp.reconstructPath(parents, source, target);
    }
}