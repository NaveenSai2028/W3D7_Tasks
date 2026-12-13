import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class set8_QueueUsingTwoStacks {
    static class MyQueue {
        Deque<Integer> inStack = new ArrayDeque<>();
        Deque<Integer> outStack = new ArrayDeque<>();

        void enqueue(int x) {
            inStack.push(x);
        }

        int dequeue() {
            shiftStacks();
            if (outStack.isEmpty()) {
                return -1;
            }
            return outStack.pop();
        }

        int peek() {
            shiftStacks();
            if (outStack.isEmpty()) {
                return -1;
            }
            return outStack.peek();
        }

        boolean isEmpty() {
            return inStack.isEmpty() && outStack.isEmpty();
        }

        private void shiftStacks() {
            if (outStack.isEmpty()) {
                while (!inStack.isEmpty()) {
                    outStack.push(inStack.pop());
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyQueue queue = new MyQueue();
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            String op = sc.next();
            if (op.equalsIgnoreCase("Enqueue")) {
                int val = sc.nextInt();
                queue.enqueue(val);
            } else if (op.equalsIgnoreCase("Dequeue")) {
                System.out.println("Dequeued = " + queue.dequeue());
            } else if (op.equalsIgnoreCase("Peek")) {
                System.out.println("Front = " + queue.peek());
            } else if (op.equalsIgnoreCase("IsEmpty")) {
                System.out.println(queue.isEmpty());
            }
        }
    }
}
