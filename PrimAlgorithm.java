import java.util.*;

public class PrimAlgorithm {
    public static MSTResult runPrim(Graph graph) {
        long startTime = System.nanoTime();

        List<Edge> mstEdges = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        int totalCost = 0;
        int operations = 0;

        List<String> nodes = graph.getNodes();
        if (nodes.isEmpty()) {
            return new MSTResult(mstEdges, totalCost, operations, 0);
        }

        String startNode = nodes.get(0);
        visited.add(startNode);

        while (visited.size() < nodes.size()) {
            Edge minEdge = null;
            int minWeight = Integer.MAX_VALUE;

            for (Edge edge : graph.getEdges()) {
                operations++;
                if ((visited.contains(edge.getFrom()) && !visited.contains(edge.getTo())) ||
                        (visited.contains(edge.getTo()) && !visited.contains(edge.getFrom()))) {

                    if (edge.getWeight() < minWeight) {
                        minWeight = edge.getWeight();
                        minEdge = edge;
                    }
                }
            }

            if (minEdge == null) {
                System.out.println("Graph is disconnected, MST not possible.");
                break;
            }

            mstEdges.add(minEdge);
            totalCost += minEdge.getWeight();
            visited.add(minEdge.getFrom());
            visited.add(minEdge.getTo());
        }

        long endTime = System.nanoTime();
        double execTimeMs = (endTime - startTime) / 1_000_000.0;

        return new MSTResult(mstEdges, totalCost, operations, execTimeMs);
    }
}
