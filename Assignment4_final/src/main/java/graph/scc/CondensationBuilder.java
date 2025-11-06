package graph.scc;
import java.util.*;
public class CondensationBuilder {
    public static Map<Integer, Set<Integer>> build(int originalN, List<List<Integer>> adj, List<List<Integer>> components) {
        int k = components.size();
        int[] compId = new int[originalN];
        for (int i = 0; i < k; i++) {
            for (int v : components.get(i)) compId[v] = i;
        }
        Map<Integer, Set<Integer>> cond = new HashMap<>();
        for (int i = 0; i < k; i++) cond.put(i, new LinkedHashSet<>());
        for (int u = 0; u < adj.size(); u++) {
            for (int v : adj.get(u)) {
                int cu = compId[u], cv = compId[v];
                if (cu != cv) cond.get(cu).add(cv);
            }
        }
        return cond;
    }
}
