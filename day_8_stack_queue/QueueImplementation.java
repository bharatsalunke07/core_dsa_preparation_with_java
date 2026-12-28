import java.util.*;

public class QueueImplementation {

    public static void main(String[] args) {

        Queue<Integer> queue = new ArrayDeque<>();

        // Enqueue
        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println("Queue: " + queue);

        // Peek
        System.out.println("Front element: " + queue.peek());

        // Dequeue
        System.out.println("Removed element: " + queue.poll());

        System.out.println("Updated Queue: " + queue);

        System.out.println("Is Queue empty? " + queue.isEmpty());
    }
}