class Node {   // Node creation
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {   // filename matches public class
    public Node head;

    // Insert at end
    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    // Delete by value
    public void delete(int key) {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        if (head.data == key) {
            head = head.next;
            return;
        }
        Node temp = head, prev = null;
        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }
        if (temp == null) {
            System.out.println("Not Found");
            return;
        }
        prev.next = temp.next; // unlink the node
    }

    // Traverse the list
    public void traverse() {
        if (head == null) {
            System.out.println("Empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Reverse the linked list
    public void reverse() {
        Node prev = null;
        Node current = head;
        Node next = null;

        while (current != null) {
            next = current.next;   // save next
            current.next = prev;   // reverse pointer
            prev = current;        // move prev forward
            current = next;        // move current forward
        }
        head = prev; // update head
    }

    // Find middle node
    public void findMiddle() {
        if (head == null) {
            System.out.println("Empty list");
            return;
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        System.out.println("Middle element: " + slow.data);
    }

    // Main method inside SinglyLinkedList class
    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        // Insert nodes
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);

        System.out.print("Original List: ");
        list.traverse();

        // Delete a node
        list.delete(20);
        System.out.print("After deleting 20: ");
        list.traverse();

        // Reverse the list
        list.reverse();
        System.out.print("Reversed List: ");
        list.traverse();

        // Find middle
        list.findMiddle();
    }
}
