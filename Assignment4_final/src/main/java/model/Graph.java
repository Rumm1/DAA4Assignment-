package model;

import java.util.*;

public class Graph {
    public int id;
    public List<String> nodes = new ArrayList<>();
    public List<Edge> edges = new ArrayList<>();
    public Map<String, Object> meta = new HashMap<>();

    public Graph() {}

    public void addNode(String name) {
        if (!nodes.contains(name)) {
            nodes.add(name);
        }
    }

    public void addEdge(String from, String to, int weight) {
        addNode(from);
        addNode(to);
        edges.add(new Edge(from, to, weight));
    }

    @Override
    public String toString() {
        return "Graph{id=" + id + ", nodes=" + nodes.size() + ", edges=" + edges.size() + "}";
    }
}
