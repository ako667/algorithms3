import java.util.ArrayList;
import java.util.List;

public class Graph {
    private List<String> nodes;
    private List<Edge> edges;

    public Graph() {
        nodes = new ArrayList<>();
        edges = new ArrayList<>();
    }

    public List<String> getNodes() {
        return nodes;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    // Для Gson
    public void setNodes(List<String> nodes) {
        this.nodes = nodes;
    }

    public void setEdges(List<Edge> edges) {
        this.edges = edges;
    }

    public void printGraph() {
        System.out.println("Nodes: " + nodes);
        for (Edge e : edges) {
            System.out.println(e);
        }
    }
}
