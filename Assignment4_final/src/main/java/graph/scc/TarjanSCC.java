package graph.scc;

import java.util.*;

/**
 * Tarjan's algorithm for Strongly Connected Components (SCC).
 * Produces list of components where each component is a list of vertices.
 * Assumes vertices are integers from 0..n-1. For mapping from names to ids,
 * caller must build their own mapping.
 */
public class TarjanSCC {
    private final List<List<Integer>> graph;
    private int n;

    private int time = 0;
    private int[] disc;
    private int[] low;
    private boolean[] onStack;
    private Deque<Integer> stack;
    private List<List<Integer>> components;

    public TarjanSCC(List<List<Integer>> graph) {
        this.graph = graph;
        this.n = graph.size();
    }

    public List<List<Integer>> run() {
        disc = new int[n];
        Arrays.fill(disc, -1);
        low = new int[n];
        onStack = new boolean[n];
        stack = new ArrayDeque<>();
        components = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (disc[i] == -1) dfs(i);
        }
        return components;
    }

    private void dfs(int u) {
        disc[u] = low[u] = time++;
        stack.push(u);
        onStack[u] = true;
        for (int v : graph.get(u)) {
            if (disc[v] == -1) {
                dfs(v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], disc[v]);
            }
        }
        if (low[u] == disc[u]) {
            List<Integer> comp = new ArrayList<>();
            while (true) {
                int v = stack.pop();
                onStack[v] = false;
                comp.add(v);
                if (v == u) break;
            }
            components.add(comp);
        }
    }
}