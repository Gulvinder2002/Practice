package Queue;

public class QueueArrayImplementation {

    int[] a;
    int front;
    int cap;
    int size;

    // Constructor
    public QueueArrayImplementation(int c) {
        cap = c;
        a = new int[cap];
        front = 0;
        size = 0;
    }

    boolean isFull() {
        return (cap == size);
    }

    boolean isEmpty() {
        return (size == 0);
    }

    public int getFront() {
        if (isEmpty())
            return -1;

        return a[front];
    }

    public int getRear() {
        if (isEmpty())
            return -1;

        return a[(front + size - 1) % cap];
    }

    public void enqueue(int x) {
        if (isFull())
            return;

        int rear = getRear();
        a[rear] =(rear+1)%cap ;
        a[rear]=x;
        size++;
    }

    public void dequeue() {
        if (isEmpty())
            return;

        front = (front + 1) % cap;
        size--;
    }

    public void printQueue() {
        for (int i = 0; i < size; i++) {
            System.out.print(a[(front + i) % cap] + " ");
        }
        System.out.println();
    }
    }