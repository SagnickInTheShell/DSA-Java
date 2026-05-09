/**
 * AI Algorithms - Search and optimization techniques
 * Topics: A* Search, Greedy Search, Hill Climbing
 */
public class AIAlgorithms {
    
    static class State implements Comparable<State> {
        int node;
        int gCost;  // Cost from start
        int hCost;  // Heuristic cost to goal
        
        State(int node, int gCost, int hCost) {
            this.node = node;
            this.gCost = gCost;
            this.hCost = hCost;
        }
        
        public int fCost() {
            return gCost + hCost;
        }
        
        public int compareTo(State other) {
            return Integer.compare(this.fCost(), other.fCost());
        }
    }
    
    // A* Search Algorithm
    public static void aStarSearch(int start, int goal, int[][] graph, int[] heuristic) {
        java.util.PriorityQueue<State> openSet = new java.util.PriorityQueue<>();
        boolean[] visited = new boolean[graph.length];
        
        openSet.add(new State(start, 0, heuristic[start]));
        
        System.out.println("A* Search:");
        while (!openSet.isEmpty()) {
            State current = openSet.poll();
            
            if (visited[current.node]) continue;
            visited[current.node] = true;
            
            System.out.println("Visited node " + current.node + " (f=" + current.fCost() + ")");
            
            if (current.node == goal) {
                System.out.println("Goal reached!");
                return;
            }
            
            for (int neighbor = 0; neighbor < graph[current.node].length; neighbor++) {
                if (graph[current.node][neighbor] > 0 && !visited[neighbor]) {
                    int newGCost = current.gCost + graph[current.node][neighbor];
                    openSet.add(new State(neighbor, newGCost, heuristic[neighbor]));
                }
            }
        }
    }
    
    // Greedy Search - Always picks locally optimal choice
    public static void greedySearch(int start, int goal, int[][] graph, int[] heuristic) {
        System.out.println("\nGreedy Search:");
        boolean[] visited = new boolean[graph.length];
        int current = start;
        
        while (current != goal && !visited[current]) {
            visited[current] = true;
            System.out.print(current + " -> ");
            
            int nextNode = -1;
            int minHeuristic = Integer.MAX_VALUE;
            
            for (int i = 0; i < graph[current].length; i++) {
                if (graph[current][i] > 0 && !visited[i] && heuristic[i] < minHeuristic) {
                    minHeuristic = heuristic[i];
                    nextNode = i;
                }
            }
            
            if (nextNode == -1) break;
            current = nextNode;
        }
        System.out.println(current);
    }
    
    public static void main(String[] args) {
        // Graph represented as adjacency matrix
        int[][] graph = {
            {0, 1, 1, 0},
            {1, 0, 1, 1},
            {1, 1, 0, 1},
            {0, 1, 1, 0}
        };
        
        // Heuristic values
        int[] heuristic = {3, 2, 1, 0};
        
        aStarSearch(0, 3, graph, heuristic);
        greedySearch(0, 3, graph, heuristic);
    }
}
