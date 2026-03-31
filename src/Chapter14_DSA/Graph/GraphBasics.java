import java.util.*;

public class GraphBasics {
    // Adjacency List representation
    private Map<Integer, List<Integer>> adjList;
    private int vertices;

    public GraphBasics(int vertices) {
        this.vertices = vertices;
        adjList = new HashMap<>();
        for (int i = 0; i < vertices; i++) {
            adjList.put(i, new ArrayList<>());
        }
    }

    // Add edge
    public void addEdge(int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u); // Undirected graph
    }

    // Print graph
    public void printGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print("Vertex " + i + ": ");
            for (int neighbor : adjList.get(i)) {
                System.out.print(neighbor + " ");
            }
            System.out.println();
        }
    }

    // BFS traversal
    public void BFS(int startVertex) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.offer(startVertex);

        System.out.print("BFS traversal: ");
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");

            for (int neighbor : adjList.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        System.out.println();
    }

    // DFS traversal (recursive)
    public void DFS(int startVertex) {
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS traversal: ");
        DFSUtil(startVertex, visited);
        System.out.println();
    }

    private void DFSUtil(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");

        for (int neighbor : adjList.get(vertex)) {
            if (!visited[neighbor]) {
                DFSUtil(neighbor, visited);
            }
        }
    }

    public static void main(String[] args) {
        GraphBasics graph = new GraphBasics(5);

        // Add edges
        graph.addEdge(0, 1);
        graph.addEdge(0, 4);
        graph.addEdge(1, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 3);
        graph.addEdge(3, 4);

        System.out.println("=== Graph Representation ===");
        graph.printGraph();

        System.out.println("\n=== Traversals ===");
        graph.BFS(0);
        graph.DFS(0);

        // Shortest path using BFS
        System.out.println("\n=== Shortest Path (BFS) ===");
        int[] distances = shortestPath(graph, 0);
        for (int i = 0; i < distances.length; i++) {
            System.out.println("Distance from 0 to " + i + ": " + distances[i]);
        }
    }

    // Shortest path using BFS
    public static int[] shortestPath(GraphBasics graph, int startVertex) {
        int[] distances = new int[graph.vertices];
        Arrays.fill(distances, -1);

        boolean[] visited = new boolean[graph.vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[startVertex] = true;
        queue.offer(startVertex);
        distances[startVertex] = 0;

        while (!queue.isEmpty()) {
            int vertex = queue.poll();

            for (int neighbor : graph.adjList.get(vertex)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                    distances[neighbor] = distances[vertex] + 1;
                }
            }
        }

        return distances;
    }
}