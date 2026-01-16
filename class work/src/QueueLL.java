class QueueNode {
    int data;
    QueueNode next;
    QueueNode(int data) { this.data = data; }
}

public class QueueLL {
    QueueNode front, rear;

    void enqueue(int data) {
        QueueNode newNode = new QueueNode(data);
        if(rear == null) { front = rear = newNode; return; }
        rear.next = newNode;
        rear = newNode;
    }

    int dequeue() {
        if(front == null) return -1;
        int data = front.data;
        front = front.next;
        if(front == null) rear = null;
        return data;
    }

    void display() {
        QueueNode temp = front;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
