package graph.dagsp;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Edge;
import model.Graph;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class DatasetGenerator {
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private static final Random rand = new Random();

    public static void main(String[] args) throws IOException {
        // Small (6-10 nodes)
        generateDataset(1, "small", 6, 8, true);
        generateDataset(2, "small", 8, 10, false);
        generateDataset(3, "small", 10, 12, true);

        // Medium (10-20 nodes)
        generateDataset(4, "medium", 10, 15, true);
        generateDataset(5, "medium", 15, 25, false);
        generateDataset(6, "medium", 20, 35, true);

        // Large (20-50 nodes)
        generateDataset(7, "large", 20, 30, true);
        generateDataset(8, "large", 35, 50, false);
        generateDataset(9, "large", 50, 70, true);

        System.out.println("✅ Generated 9 datasets in /data/");
    }

    private static void generateDataset(int id, String category, int nodesCount, int edgesCount, boolean cyclic) throws IOException {
        List<String> nodes = new ArrayList<>();
        for (int i = 0; i < nodesCount; i++) {
            nodes.add("N" + i);
        }

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < edgesCount; i++) {
            String from = nodes.get(rand.nextInt(nodesCount));
            String to = nodes.get(rand.nextInt(nodesCount));
            if (from.equals(to)) continue;
            int weight = rand.nextInt(10) + 1;
            edges.add(new Edge(from, to, weight));
        }

        if (cyclic && nodesCount >= 3) {
            edges.add(new Edge("N0", "N1", 5));
            edges.add(new Edge("N1", "N2", 5));
            edges.add(new Edge("N2", "N0", 5));
        }

        Graph graph = new Graph();
        graph.id = id;
        graph.nodes = nodes;
        graph.edges = edges;

        InputWrapper wrapper = new InputWrapper();
        wrapper.graphs = Collections.singletonList(graph);

        try (FileWriter writer = new FileWriter("data/" + category + "_graph_" + id + ".json")) {
            gson.toJson(wrapper, writer);
        }
    }

    public static class InputWrapper {
        public List<Graph> graphs;
    }
}
