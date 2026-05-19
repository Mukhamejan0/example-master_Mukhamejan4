import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class DijkstraSearch<T> extends Search<T> {
    private final Set<T> unsettledNodes;
    private final Map<T, Double> distances;
    private final WeightedGraph<T> graph;

    public DijkstraSearch(WeightedGraph<T> graph, T source) {
        super(source);
        this.graph = graph;
        unsettledNodes = new HashSet<>();
        distances = new HashMap<>();

        dijkstra();
    }

    private void dijkstra() {
        distances.put(source, 0.0);
        unsettledNodes.add(source);

        while (!unsettledNodes.isEmpty()) {
            T current = getVertexWithMinimumWeight(unsettledNodes);

            marked.add(current);
            unsettledNodes.remove(current);

            // Iterate directly over the adjacent-vertex map — no Edge class needed
            Vertex<T> currentVertex = graph.getVertex(current);
            for (Map.Entry<Vertex<T>, Double> entry : currentVertex.getAdjacentVertices().entrySet()) {
                T neighbor       = entry.getKey().getData();
                double edgeWeight = entry.getValue();

                double newDist = getShortestDistance(current) + edgeWeight;

                if (getShortestDistance(neighbor) > newDist) {
                    distances.put(neighbor, newDist);
                    edgeTo.put(neighbor, current);
                    unsettledNodes.add(neighbor);
                }
            }
        }
    }

    private T getVertexWithMinimumWeight(Set<T> nodes) {
        T minimum = null;
        for (T node : nodes) {
            if (minimum == null || getShortestDistance(node) < getShortestDistance(minimum))
                minimum = node;
        }
        return minimum;
    }

    private double getShortestDistance(T node) {
        Double d = distances.get(node);
        return (d == null) ? Double.MAX_VALUE : d;
    }
}