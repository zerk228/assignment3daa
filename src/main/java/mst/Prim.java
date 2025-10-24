package mst;

import java.util.*;

public class Prim {

    public static Result run(Graph graph) {
        long start = System.currentTimeMillis();
        Set<String> visited = new HashSet<>();
        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;
        int operations = 0;

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        String startVertex = graph.vertices.get(0);
        visited.add(startVertex);
        pq.addAll(graph.getAdjEdges(startVertex));

        while (visited.size() < graph.vertices.size() && !pq.isEmpty()) {
            Edge e = pq.poll();
            operations++;
            String next = visited.contains(e.u) ? e.v : e.u;
            if (visited.contains(next)) continue;

            mst.add(e);
            totalCost += e.weight;
            visited.add(next);

            for (Edge edge : graph.getAdjEdges(next)) {
                String other = edge.u.equals(next) ? edge.v : edge.u;
                if (!visited.contains(other)) pq.add(edge);
            }
        }

        long end = System.currentTimeMillis();
        return new Result("Prim", mst, totalCost, operations, end - start);
    }
}
