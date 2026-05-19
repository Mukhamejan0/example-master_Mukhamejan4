import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph<T> {
    private final boolean undirected;
    // Each data value maps to its Vertex object (replaces Map<Vertex, List<Edge<Vertex>>>)
    private final Map<T, Vertex<T>> map = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T data) {
        if (hasVertex(data)) return;
        map.put(data, new Vertex<>(data));
    }

    public void addEdge(T sourceData, T destData, double weight) {
        if (!hasVertex(sourceData)) addVertex(sourceData);
        if (!hasVertex(destData))   addVertex(destData);

        Vertex<T> source = map.get(sourceData);
        Vertex<T> dest   = map.get(destData);

        if (source.equals(dest)) return;              // no self-loops
        if (hasEdge(sourceData, destData)) return;    // no parallel edges

        source.addAdjacentVertex(dest, weight);

        if (undirected)
            dest.addAdjacentVertex(source, weight);
    }

    public boolean hasVertex(T data) {
        return map.containsKey(data);
    }

    public boolean hasEdge(T sourceData, T destData) {
        if (!hasVertex(sourceData)) return false;
        Vertex<T> dest = map.get(destData);
        return map.get(sourceData).getAdjacentVertices().containsKey(dest);
    }

    public Vertex<T> getVertex(T data) {
        return map.get(data);
    }

    public List<Vertex<T>> adjacencyList(T data) {
        if (!hasVertex(data)) return null;
        return new ArrayList<>(map.get(data).getAdjacentVertices().keySet());
    }

    public int getVerticesCount() {
        return map.size();
    }

    public int getEdgesCount() {
        int count = 0;
        for (Vertex<T> v : map.values())
            count += v.getAdjacentVertices().size();
        return undirected ? count / 2 : count;
    }
}