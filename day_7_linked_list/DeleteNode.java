public class DeleteNode {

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

    public void delete(int key) {

        if (head == null) {
            return;
        }

        // Delete head node
        if (head.data == key) {
            head = head.next;
            return;
        }

        Node current = head;

        while (current.next != null &&
               current.next.data != key) {

            current = current.next;
        }

        // Target found
        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    public void display() {

        Node current = head;

        while (current != null) {
            System.out.print(current.data + " → ");
            current = current.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        DeleteNode list = new DeleteNode();

        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);

        System.out.println("Before deletion:");
        list.display();

        list.delete(30);

        System.out.println("After deletion:");
        list.display();
    }
}