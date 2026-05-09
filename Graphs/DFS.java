/**
 * Depth-First Search (DFS) - Graph Traversal
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
public class DFS {
    
    private int vertices;
    private java.util.LinkedList<Integer>[] adjacencyList;
    
    @SuppressWarnings("unchecked")
    public DFS(int vertices) {
        this.vertices = vertices;
        adjacencyList = new java.util.LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new java.util.LinkedList<>();
        }
    }
    
    public void addEdge(int u, int v) {
        adjacencyList[u].add(v);
    }
    
    // DFS traversal using recursion
    public void dfs(int start) {
        boolean[] visited = new boolean[vertices];
        System.out.print("DFS: ");
        dfsHelper(start, visited);
        System.out.println();
    }
    
    private void dfsHelper(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.print(vertex + " ");
        
        for (int neighbor : adjacencyList[vertex]) {
            if (!visited[neighbor]) {
                dfsHelper(neighbor, visited);
            }
        }
    }
    
    public static void main(String[] args) {
        DFS graph = new DFS(5);
        
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        
        graph.dfs(0);
    }
}
