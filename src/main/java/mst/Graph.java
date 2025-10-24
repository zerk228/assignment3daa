package mst;

import java.util.*;

public class Graph {
    List<String> vertices;
    List<Edge> edges;

    public Graph(List<String> vertices, List<Edge> edges) {
        this.vertices = vertices;
        this.edges = edges;
    }

    public List<Edge> getAdjEdges(String vertex) {
        List<Edge> adj = new ArrayList<>();
        for (Edge e : edges) {
            if (e.u.equals(vertex) || e.v.equals(vertex)) adj.add(e);
        }
        return adj;
    }
}
