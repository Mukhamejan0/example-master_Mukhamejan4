import java.util.LinkedList;
import java.util.Queue;

public class BreadthFirstSearch<T> extends Search<T> {

    public BreadthFirstSearch(WeightedGraph<T> graph, T source) {
        super(source);
        bfs(graph, source);
    }

    private void bfs(WeightedGraph<T> graph, T start) {
        marked.add(start);

        Queue<T> queue = new LinkedList<>();
        queue.add(start);

        while (!queue.isEmpty()) {
            T current = queue.remove();

            for (Vertex<T> neighborVertex : graph.adjacencyList(current)) {
                T neighbor = neighborVertex.getData();
                if (!marked.contains(neighbor)) {
                    marked.add(neighbor);
                    edgeTo.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
    }
}