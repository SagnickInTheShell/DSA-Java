/**
 * Graph Basics - Representation and Structure
 * Topics: Adjacency Matrix, Adjacency List
 */
public class GraphBasics {
    
    private int vertices;
    private java.util.LinkedList<Integer>[] adjacencyList;
    
    @SuppressWarnings("unchecked")
    public GraphBasics(int vertices) {
        this.vertices = vertices;
        adjacencyList = new java.util.LinkedList[vertices];
        
        for (int i = 0; i < vertices; i++) {
            adjacencyList[i] = new java.util.LinkedList<>();
        }
    }
    
    // Add edge (undirected)
    public void addEdge(int u, int v) {
        adjacencyList[u].add(v);
        adjacencyList[v].add(u);
    }
    
    // Add edge (directed)
    public void addDirectedEdge(int u, int v) {
        adjacencyList[u].add(v);
    }
    
    // Display graph
    public void display() {
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " -> ");
            for (int j : adjacencyList[i]) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String[] args) {
        GraphBasics graph = new GraphBasics(4);
        
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(2, 3);
        
        System.out.println("Graph Representation:");
        graph.display();
    }
}
