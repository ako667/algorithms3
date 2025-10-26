import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            Gson gson = new Gson();
            GraphList graphList = gson.fromJson(new FileReader("src/input.json"), GraphList.class);

            if (graphList.getGraphs() == null || graphList.getGraphs().isEmpty()) {
                System.out.println("No graphs found in JSON.");
                return;
            }

            List<Map<String, Object>> results = new ArrayList<>();

            for (int i = 0; i < graphList.getGraphs().size(); i++) {
                Graph graph = graphList.getGraphs().get(i);

                System.out.println("Processing Graph ID " + (i + 1) + "...");
                System.out.println("Nodes: " + graph.getNodes().size());
                System.out.println("Edges: " + graph.getEdges().size());

                MSTResult primResult = PrimAlgorithm.runPrim(graph);
                MSTResult kruskalResult = KruskalAlgorithm.runKruskal(graph);

                primResult.printResult("Prim");
                kruskalResult.printResult("Kruskal");

                Map<String, Object> resultEntry = new LinkedHashMap<>();
                resultEntry.put("graph_id", i + 1);

                Map<String, Object> inputStats = new LinkedHashMap<>();
                inputStats.put("vertices", graph.getNodes().size());
                inputStats.put("edges", graph.getEdges().size());
                resultEntry.put("input_stats", inputStats);

                resultEntry.put("prim", createAlgoMap(primResult));
                resultEntry.put("kruskal", createAlgoMap(kruskalResult));

                results.add(resultEntry);
            }

            Map<String, Object> outputJson = new HashMap<>();
            outputJson.put("results", results);

            try (FileWriter writer = new FileWriter("src/output.json")) {
                Gson gsonPretty = new GsonBuilder().setPrettyPrinting().create();
                gsonPretty.toJson(outputJson, writer);
                System.out.println("\n✅ Results saved to output.json");
            }

        } catch (IOException e) {
            System.out.println("Error reading input.json: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Map<String, Object> createAlgoMap(MSTResult result) {
        Map<String, Object> algo = new LinkedHashMap<>();
        algo.put("mst_edges", result.getMstEdges());
        algo.put("total_cost", result.getTotalCost());
        algo.put("operations_count", result.getOperationsCount());
        algo.put("execution_time_ms", result.getExecutionTimeMs());
        return algo;
    }
}
