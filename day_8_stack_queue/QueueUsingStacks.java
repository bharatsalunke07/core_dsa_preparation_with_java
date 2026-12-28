import java.util.*;

public class QueueUsingStacks {

    static class MyQueue {

        Deque<Integer> stack1 = new ArrayDeque<>();
        Deque<Integer> stack2 = new ArrayDeque<>();

        public void enqueue(int value) {
            stack1.push(value);
        }

        public int dequeue() {

            if (stack1.isEmpty() && stack2.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }

            if (stack2.isEmpty()) {

                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }

            return stack2.pop();
        }

        public int peek() {

            if (stack1.isEmpty() && stack2.isEmpty()) {
                throw new NoSuchElementException("Queue is empty");
            }

            if (stack2.isEmpty()) {

                while (!stack1.isEmpty()) {
                    stack2.push(stack1.pop());
                }
            }

            return stack2.peek();
        }

        public boolean isEmpty() {
            return stack1.isEmpty() && stack2.isEmpty();
        }
    }

    public static void main(String[] args) {

        MyQueue queue = new MyQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Front: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());

        System.out.println("Removed: " + queue.dequeue());

        System.out.println("Is empty? " + queue.isEmpty());
    }
}