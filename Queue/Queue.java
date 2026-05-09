/**
 * Queue Implementation - FIFO Data Structure
 * Topics: Enqueue, Dequeue, Peek
 */
public class Queue {
    private int[] arr;
    private int front, rear, size, capacity;
    
    public Queue(int size) {
        capacity = size;
        arr = new int[capacity];
        front = -1;
        rear = -1;
        size = 0;
    }
    
    // Enqueue element
    public void enqueue(int value) {
        if (size == capacity) {
            System.out.println("Queue Overflow!");
            return;
        }
        if (front == -1) front = 0;
        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;
    }
    
    // Dequeue element
    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue Underflow!");
            return -1;
        }
        int value = arr[front];
        front = (front + 1) % capacity;
        size--;
        return value;
    }
    
    // Peek at front element
    public int peek() {
        if (size == 0) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return arr[front];
    }
    
    // Check if empty
    public boolean isEmpty() {
        return size == 0;
    }
    
    public static void main(String[] args) {
        Queue queue = new Queue(5);
        
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        
        System.out.println("Front element: " + queue.peek());
        System.out.println("Dequeued: " + queue.dequeue());
    }
}
