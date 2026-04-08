import java.util.*;

public class Task2_InsertDelete {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }

        int q = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < q; i++) {
            String command = scanner.nextLine();

            if (command.equals("Insert")) {
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                list.add(x, y);
            } else if (command.equals("Delete")) {
                int x = scanner.nextInt();
                list.remove(x);
            }
            scanner.nextLine();
        }

        for (int num : list) {
            System.out.print(num + " ");
        }
    }
}