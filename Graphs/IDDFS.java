/**
 * Iterative Deepening Depth-First Search (IDDFS)
 * Combines DFS with BFS benefits
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
public class IDDFS {
    
    private int vertices;
    private java.util.LinkedList<Integer>[] adjacencyList;
    
    @SuppressWarnings("unchecked")
    public IDDFS(int vertices) {
        this.vertices = vertices;
        adjacencyList = new java.util.LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new java.util.LinkedList<>();
        }
    }
    
    public void addEdge(int u, int v) {
        adjacencyList[u].add(v);
    }
    
    // DFS with depth limit
    private boolean dfsWithLimit(int vertex, int depthLimit, boolean[] visited) {
        if (depthLimit < 0) return false;
        
        visited[vertex] = true;
        System.out.print(vertex + " ");
        
        if (depthLimit == 0) return true;
        
        for (int neighbor : adjacencyList[vertex]) {
            if (!visited[neighbor]) {
                if (dfsWithLimit(neighbor, depthLimit - 1, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    // IDDFS main algorithm
    public void iddfs(int start, int maxDepth) {
        for (int depth = 0; depth <= maxDepth; depth++) {
            System.out.print("Depth " + depth + ": ");
            boolean[] visited = new boolean[vertices];
            dfsWithLimit(start, depth, visited);
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        IDDFS graph = new IDDFS(5);
        
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 4);
        
        graph.iddfs(0, 3);
    }
}
