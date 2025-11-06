package graph.app;

import graph.scc.TarjanSCC;
import graph.topo.TopologicalSort;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Combined Assignment4 project - demo runner");
        // Minimal example graph (0->1->2->0 makes an SCC; 2->3 is acyclic)
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < 4; i++) g.add(new ArrayList<>());
        g.get(0).add(1);
        g.get(1).add(2);
        g.get(2).add(0);
        g.get(2).add(3);

        TarjanSCC tarjan = new TarjanSCC(g);
        List<List<Integer>> comps = tarjan.run();
        System.out.println("SCCs: " + comps);

        // Note: TopologicalSort and DAG SP classes were copied from student submissions.
        System.out.println("Demo finished.");
    }
}