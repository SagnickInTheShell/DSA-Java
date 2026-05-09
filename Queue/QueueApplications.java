/**
 * Queue Applications - Practical use cases
 * Topics: BFS, Level Order Traversal, Scheduling
 */
public class QueueApplications {
    
    // Simple queue operations
    public static void demonstrateQueue() {
        java.util.Queue<Integer> queue = new java.util.LinkedList<>();
        
        // Enqueue operations
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        
        System.out.println("Queue: " + queue);
        
        // Peek
        System.out.println("Front: " + queue.peek());
        
        // Dequeue
        System.out.println("Dequeued: " + queue.poll());
        System.out.println("Queue after dequeue: " + queue);
    }
    
    // Circular Queue check
    public static void demonstrateCircularQueue() {
        System.out.println("\nCircular Queue operations:");
        System.out.println("- Useful for memory efficient operations");
        System.out.println("- Elements wrap around in array");
    }
    
    public static void main(String[] args) {
        demonstrateQueue();
        demonstrateCircularQueue();
    }
}
