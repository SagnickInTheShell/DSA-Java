/**
 * Uniform Cost Search (UCS) - Weighted Graph Traversal
 * Time Complexity: O(E log V)
 * Priority given to minimum cost path
 */
public class UCS {
    
    static class Edge implements Comparable<Edge> {
        int destination;
        int cost;
        
        Edge(int destination, int cost) {
            this.destination = destination;
            this.cost = cost;
        }
        
        public int compareTo(Edge other) {
            return this.cost - other.cost;
        }
    }
    
    private int vertices;
    private java.util.LinkedList<Edge>[] adjacencyList;
    
    @SuppressWarnings("unchecked")
    public UCS(int vertices) {
        this.vertices = vertices;
        adjacencyList = new java.util.LinkedList[vertices];
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new java.util.LinkedList<>();
        }
    }
    
    public void addEdge(int u, int v, int cost) {
        adjacencyList[u].add(new Edge(v, cost));
        adjacencyList[v].add(new Edge(u, cost));
    }
    
    // UCS algorithm
    public void ucs(int start) {
        int[] costToReach = new int[vertices];
        boolean[] visited = new boolean[vertices];
        java.util.PriorityQueue<Edge> pq = new java.util.PriorityQueue<>();
        
        for (int i = 0; i < vertices; i++) {
            costToReach[i] = Integer.MAX_VALUE;
        }
        
        costToReach[start] = 0;
        pq.add(new Edge(start, 0));
        
        System.out.println("UCS traversal:");
        while (!pq.isEmpty()) {
            Edge current = pq.poll();
            int u = current.destination;
            
            if (visited[u]) continue;
            visited[u] = true;
            
            System.out.println("Vertex " + u + " with cost " + costToReach[u]);
            
            for (Edge edge : adjacencyList[u]) {
                if (!visited[edge.destination]) {
                    int newCost = costToReach[u] + edge.cost;
                    if (newCost < costToReach[edge.destination]) {
                        costToReach[edge.destination] = newCost;
                        pq.add(new Edge(edge.destination, newCost));
                    }
                }
            }
        }
    }
    
    public static void main(String[] args) {
        UCS graph = new UCS(5);
        
        graph.addEdge(0, 1, 4);
        graph.addEdge(0, 2, 2);
        graph.addEdge(1, 3, 5);
        graph.addEdge(2, 3, 8);
        
        graph.ucs(0);
    }
}
