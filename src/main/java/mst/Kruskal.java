package mst;

import java.util.*;

public class Kruskal {

    static class DSU {
        Map<String, String> parent = new HashMap<>();

        void makeSet(String v) { parent.put(v, v); }

        String find(String v) {
            if (parent.get(v).equals(v)) return v;
            parent.put(v, find(parent.get(v)));
            return parent.get(v);
        }

        void union(String a, String b) {
            a = find(a);
            b = find(b);
            if (!a.equals(b)) parent.put(b, a);
        }
    }

    public static Result run(Graph graph) {
        long start = System.currentTimeMillis();
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;
        int operations = 0;

        DSU dsu = new DSU();
        for (String v : graph.vertices) dsu.makeSet(v);

        List<Edge> sorted = new ArrayList<>(graph.edges);
        Collections.sort(sorted);

        for (Edge e : sorted) {
            operations++;
            if (!dsu.find(e.u).equals(dsu.find(e.v))) {
                dsu.union(e.u, e.v);
                mst.add(e);
                totalCost += e.weight;
            }
        }

        long end = System.currentTimeMillis();
        return new Result("Kruskal", mst, totalCost, operations, end - start);
    }
}
