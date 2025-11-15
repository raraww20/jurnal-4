public class Queue {
    Nodequeue front, rear;

    public void enqueue(Node data) {
        Nodequeue newNode = new Nodequeue(data);

        if (rear == null) {
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    Node dequeue() {
        if (front == null) return null;

        Node temp = front.data;
        front = front.next;

        if (front == null) rear = null;

        return temp;
    }

    boolean isEmpty() {
        return front == null;
    }
}    
