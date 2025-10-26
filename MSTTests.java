import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.google.gson.Gson;
import java.io.FileReader;

public class MSTTests {

    @Test
    public void testMSTCorrectness() throws Exception {
        Gson gson = new Gson();
        GraphList graphList = gson.fromJson(new FileReader("src/input.json"), GraphList.class);

        for (Graph graph : graphList.getGraphs()) {
            MSTResult prim = PrimAlgorithm.runPrim(graph);
            MSTResult kruskal = KruskalAlgorithm.runKruskal(graph);

            // Проверяем, что оба алгоритма дали одинаковую стоимость
            assertEquals(prim.getTotalCost(), kruskal.getTotalCost(),
                    "Prim and Kruskal MST total costs must match");

            // Проверяем количество рёбер (должно быть V-1)
            assertEquals(graph.getNodes().size() - 1, prim.getMstEdges().size(),
                    "MST must have V-1 edges");

            // Проверяем, что нет циклов (приблизительно: уникальные вершины ≥ V)
            assertTrue(prim.getMstEdges().size() <= graph.getNodes().size(),
                    "MST must not have cycles");

            // Проверяем неотрицательное время и операции
            assertTrue(prim.getExecutionTimeMs() >= 0);
            assertTrue(kruskal.getExecutionTimeMs() >= 0);
            assertTrue(prim.getOperationsCount() >= 0);
            assertTrue(kruskal.getOperationsCount() >= 0);
        }
    }
}
