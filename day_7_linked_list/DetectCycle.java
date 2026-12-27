public class DetectCycle {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;

    public void insert(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    public boolean hasCycle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        DetectCycle list = new DetectCycle();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        // Create a cycle: 40 points back to 20
        Node secondNode = list.head.next;
        Node lastNode = list.head.next.next.next;

        lastNode.next = secondNode;

        if (list.hasCycle()) {
            System.out.println("Cycle detected");
        } else {
            System.out.println("No cycle detected");
        }
    }
}