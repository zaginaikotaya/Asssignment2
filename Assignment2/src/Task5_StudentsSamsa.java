import java.util.*;

public class Task5_StudentsSamsa {
    public static void main(String[] args) {

        int[] students = {1,1,0,0};
        int[] samsa = {0,1,0,1};

        Queue<Integer> queue = new LinkedList<>();
        Stack<Integer> stack = new Stack<>();

        for (int s : students) queue.add(s);
        for (int i = samsa.length - 1; i >= 0; i--) {
            stack.push(samsa[i]);
        }

        int count = 0;

        while (!queue.isEmpty() && count < queue.size()) {
            if (queue.peek().equals(stack.peek())) {
                queue.poll();
                stack.pop();
                count = 0;
            } else {
                queue.add(queue.poll());
                count++;
            }
        }

        System.out.println(queue.size());
    }
}
