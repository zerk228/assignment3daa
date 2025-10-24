package mst;

import com.google.gson.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        Gson gson = new Gson();

        String[] inputFiles = {
                "src/main/resources/smallinputs.json",
                "src/main/resources/mediuminputs.json",
                "src/main/resources/largeinputs.json"
        };

        for (String inputFile : inputFiles) {
            String outputFile = inputFile.replace("inputs", "outputs");

            System.out.println("\n=== Processing file: " + inputFile + " ===");

            JsonObject input = gson.fromJson(new FileReader(inputFile), JsonObject.class);
            JsonArray graphs = input.getAsJsonArray("graphs");
            JsonArray outputResults = new JsonArray();

            for (JsonElement el : graphs) {
                JsonObject g = el.getAsJsonObject();

                List<String> vertices = new ArrayList<>();
                g.getAsJsonArray("vertices").forEach(v -> vertices.add(v.getAsString()));

                List<Edge> edges = new ArrayList<>();
                g.getAsJsonArray("edges").forEach(e -> {
                    JsonObject obj = e.getAsJsonObject();
                    edges.add(new Edge(
                            obj.get("u").getAsString(),
                            obj.get("v").getAsString(),
                            obj.get("weight").getAsInt()
                    ));
                });

                Graph graph = new Graph(vertices, edges);

                // запуск
                Result prim = Prim.run(graph);
                Result kruskal = Kruskal.run(graph);

                // вывод
                System.out.println("Graph: " + g.get("name").getAsString());
                System.out.println(prim);
                System.out.println(kruskal);
                System.out.println();

                JsonObject resultObj = new JsonObject();
                resultObj.addProperty("graph", g.get("name").getAsString());
                resultObj.addProperty("prim_total_cost", prim.totalCost);
                resultObj.addProperty("kruskal_total_cost", kruskal.totalCost);
                resultObj.addProperty("prim_time_ms", prim.timeMs);
                resultObj.addProperty("kruskal_time_ms", kruskal.timeMs);
                resultObj.addProperty("prim_ops", prim.operations);
                resultObj.addProperty("kruskal_ops", kruskal.operations);

                JsonArray primEdges = new JsonArray();
                for (Edge e : prim.mstEdges) primEdges.add(e.toString());
                resultObj.add("prim_edges", primEdges);

                JsonArray kruskalEdges = new JsonArray();
                for (Edge e : kruskal.mstEdges) kruskalEdges.add(e.toString());
                resultObj.add("kruskal_edges", kruskalEdges);

                outputResults.add(resultObj);
            }

            // результаты
            try (FileWriter writer = new FileWriter(outputFile)) {
                gson.toJson(outputResults, writer);
            }

            System.out.println();
        }

        System.out.println();
    }
}
