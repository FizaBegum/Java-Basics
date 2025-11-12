class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Queue {
    Node front, rear;

    // enqueue operation
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (rear == null) { // if queue is empty
            front = rear = newNode;
        } else {
            rear.next = newNode; // link new node at rear
            rear = newNode; // update rear
        }
        System.out.println(value + " enqueued to queue");
    }

    // dequeue operation
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty! Cannot dequeue");
            return -1;
        }
        int removedValue = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return removedValue;
    }

    // peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        Node current = front;
        System.out.print("Queue: ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}

// Main class (separate)
public class QueueLinkedList {
    public static void main(String[] args) {
        Queue queue = new Queue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("Front element: " + queue.peek());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        queue.display();
    }
}
