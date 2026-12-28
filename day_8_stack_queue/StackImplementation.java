import java.util.*;

public class StackImplementation {

    public static void main(String[] args) {

        Deque<Integer> stack = new ArrayDeque<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);

        // Peek
        System.out.println("Top element: " + stack.peek());

        // Pop
        System.out.println("Removed element: " + stack.pop());

        System.out.println("Updated Stack: " + stack);

        // Check empty
        System.out.println("Is Stack empty? " + stack.isEmpty());
    }
}