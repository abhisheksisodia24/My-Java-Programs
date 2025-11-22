import java.util.Scanner;
import java.util.Stack;

class MyQueue {
    Stack<Integer> input = new Stack<>();
    Stack<Integer> output = new Stack<>();

    public void push(int x) {
        input.push(x);
    }

    public int pop() {
        if (output.isEmpty()) {
            while (!input.isEmpty()) {
                output.push(input.pop());
            }
        }
        return output.pop();
    }
}

public class QueueUsingStacks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyQueue q = new MyQueue();
        int count = scanner.nextInt();
        for (int i = 0; i < count; i++) {
            q.push(scanner.nextInt());
        }
        System.out.println(q.pop());
        System.out.println(q.pop());
        scanner.close();
    }
}