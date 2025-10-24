package mst;

public class Edge implements Comparable<Edge> {
    String u, v;
    int weight;

    public Edge(String u, String v, int weight) {
        this.u = u;
        this.v = v;
        this.weight = weight;
    }

    @Override
    public int compareTo(Edge o) {
        return Integer.compare(this.weight, o.weight);
    }

    @Override
    public String toString() {
        return "(" + u + " - " + v + ": " + weight + ")";
    }
}
