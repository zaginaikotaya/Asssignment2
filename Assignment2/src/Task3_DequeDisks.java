import java.util.*;

public class Task3_DequeDisks {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Deque<Integer> deque = new LinkedList<>();

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            int type = scanner.nextInt();

            if (type == 1) {
                int x = scanner.nextInt();
                deque.addFirst(x);
            } else if (type == 2) {
                int x = scanner.nextInt();
                deque.addLast(x);
            } else if (type == 3) {
                System.out.println(deque.removeFirst());
            } else if (type == 4) {
                System.out.println(deque.removeLast());
            }
        }
    }
}