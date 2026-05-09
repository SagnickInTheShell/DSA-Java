/**
 * Breadth-First Search (BFS) - Graph Traversal
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
public class BFS {
    
    private int vertices;
    private java.util.LinkedList<Integer>[] adjacencyList;
    
    @SuppressWarnings("unchecked")
    public BFS(int vertices) {
        this.vertices = vertices;
        adjacencyList = new java.util.LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new java.util.LinkedList<>();
        }
    }
    
    public void addEdge(int u, int v) {
        adjacencyList[u].add(v);
    }
    
    // BFS traversal
    public void bfs(int start) {
        boolean[] visited = new boolean[vertices];
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        
        visited[start] = true;
        queue.add(start);
        
        System.out.print("BFS: ");
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            System.out.print(vertex + " ");
            
            for (int neighbor : adjacencyList[vertex]) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        BFS graph = new BFS(5);
        
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        
        graph.bfs(0);
    }
}
