package graph.topo;

import java.util.*;

public class TopologicalSort {

    private int pushCount = 0;
    private int popCount = 0;

    public List<Integer> sortDFS(Map<Integer, List<Integer>> dag) {
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();

        for (Integer node : dag.keySet()) {
            if (!visited.contains(node)) {
                dfs(node, dag, visited, stack);
            }
        }

        List<Integer> topoOrder = new ArrayList<>(stack);
        Collections.reverse(topoOrder);
        return topoOrder;
    }

    private void dfs(Integer node, Map<Integer, List<Integer>> dag, 
                     Set<Integer> visited, Deque<Integer> stack) {
        visited.add(node);
        pushCount++;
        for (Integer neighbor : dag.getOrDefault(node, Collections.emptyList())) {
            if (!visited.contains(neighbor)) {
                dfs(neighbor, dag, visited, stack);
            }
        }
        stack.push(node);
        popCount++;
    }

    public int getPushCount() {
        return pushCount;
    }

    public int getPopCount() {
        return popCount;
    }
}