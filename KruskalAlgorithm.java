import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

public class KruskalAlgorithm {
    public static MSTResult runKruskal(Graph graph) {
        long startTime = System.nanoTime();

        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;
        AtomicInteger operations = new AtomicInteger(0);

        List<Edge> sortedEdges = new ArrayList<>(graph.getEdges());
        sortedEdges.sort(Comparator.comparingInt(Edge::getWeight));

        Map<String, String> parent = new HashMap<>();
        for (String node : graph.getNodes()) {
            parent.put(node, node);
        }

        java.util.function.Function<String, String> find = new java.util.function.Function<>() {
            @Override
            public String apply(String node) {
                operations.incrementAndGet();
                if (!parent.get(node).equals(node)) {
                    parent.put(node, this.apply(parent.get(node)));
                }
                return parent.get(node);
            }
        };

        java.util.function.BiConsumer<String, String> union = (a, b) -> {
            operations.incrementAndGet();
            String rootA = find.apply(a);
            String rootB = find.apply(b);
            if (!rootA.equals(rootB)) {
                parent.put(rootA, rootB);
            }
        };

        for (Edge edge : sortedEdges) {
            String rootA = find.apply(edge.getFrom());
            String rootB = find.apply(edge.getTo());

            if (!rootA.equals(rootB)) {
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                union.accept(rootA, rootB);
            }

            if (mstEdges.size() == graph.getNodes().size() - 1) {
                break;
            }
        }

        long endTime = System.nanoTime();
        double execTimeMs = (endTime - startTime) / 1_000_000.0;

        return new MSTResult(mstEdges, totalCost, operations.get(), execTimeMs);
    }
}
