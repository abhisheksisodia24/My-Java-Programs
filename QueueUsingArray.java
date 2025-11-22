import java.util.Scanner;

class SimpleQueue {
    int maxSize;
    int[] queueArray;
    int front;
    int rear;
    int nItems;

    public SimpleQueue(int size) {
        this.maxSize = size;
        this.queueArray = new int[maxSize];
        this.front = 0;
        this.rear = -1;
        this.nItems = 0;
    }

    public void insert(int j) {
        if (nItems < maxSize) {
            if (rear == maxSize - 1)
                rear = -1;
            queueArray[++rear] = j;
            nItems++;
        } else {
            System.out.println("Queue is full.");
        }
    }

    public int remove() {
        if (nItems > 0) {
            int temp = queueArray[front++];
            if (front == maxSize)
                front = 0;
            nItems--;
            return temp;
        }
        System.out.println("Queue is empty.");
        return -1;
    }
}

public class QueueUsingArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleQueue queue = new SimpleQueue(5);
        int count = scanner.nextInt();
        for (int i = 0; i < count; i++) {
            queue.insert(scanner.nextInt());
        }
        System.out.println(queue.remove());
        System.out.println(queue.remove());
        scanner.close();
    }
}