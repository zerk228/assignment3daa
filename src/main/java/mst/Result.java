package mst;

import java.util.List;

public class Result {
    String algorithm;
    List<Edge> mstEdges;
    int totalCost;
    int operations;
    long timeMs;

    public Result(String algorithm, List<Edge> mstEdges, int totalCost, int operations, long timeMs) {
        this.algorithm = algorithm;
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operations = operations;
        this.timeMs = timeMs;
    }

    @Override
    public String toString() {
        return "\nAlgorithm: " + algorithm +
                "\nMST edges: " + mstEdges +
                "\nTotal cost: " + totalCost +
                "\nOperations: " + operations +
                "\nTime (ms): " + timeMs + "\n";
    }
}
