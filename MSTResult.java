import java.util.List;  // ✅ обязательно добавляем
// если Edge в другом пакете — добавь:
import java.util.ArrayList;

public class MSTResult {
    private List<Edge> mstEdges;
    private int totalCost;
    private int operationsCount;
    private double executionTimeMs;

    public MSTResult(List<Edge> mstEdges, int totalCost, int operationsCount, double executionTimeMs) {
        this.mstEdges = mstEdges;
        this.totalCost = totalCost;
        this.operationsCount = operationsCount;
        this.executionTimeMs = executionTimeMs;
    }

    public List<Edge> getMstEdges() {
        return mstEdges;
    }

    public int getTotalCost() {
        return totalCost;
    }

    public int getOperationsCount() {
        return operationsCount;
    }

    public double getExecutionTimeMs() {
        return executionTimeMs;
    }

    public void printResult(String algoName) {
        System.out.println("=== " + algoName + " Algorithm ===");
        System.out.println("MST Edges: " + mstEdges);
        System.out.println("Total Cost: " + totalCost);
        System.out.println("Operations: " + operationsCount);
        System.out.println("Execution Time (ms): " + executionTimeMs);
        System.out.println();
    }
}
