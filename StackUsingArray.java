import java.util.Scanner;

class SimpleStack {
    int maxSize;
    int[] stackArray;
    int top;

    public SimpleStack(int size) {
        this.maxSize = size;
        this.stackArray = new int[maxSize];
        this.top = -1;
    }

    public void push(int j) {
        if (top < maxSize - 1) {
            stackArray[++top] = j;
        } else {
            System.out.println("Stack is full.");
        }
    }

    public int pop() {
        if (top >= 0) {
            return stackArray[top--];
        }
        System.out.println("Stack is empty.");
        return -1;
    }
}

public class StackUsingArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SimpleStack stack = new SimpleStack(5);
        int count = scanner.nextInt();
        for (int i = 0; i < count; i++) {
            stack.push(scanner.nextInt());
        }
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        scanner.close();
    }
}