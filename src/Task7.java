import java.util.ArrayList;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> unique = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (!unique.contains(x)) {
                unique.add(x);
            }
        }

        for (int i = 0; i < unique.size(); i++) {
            System.out.print(unique.get(i));
            if (i < unique.size() - 1) {
                System.out.print(" ");
            }
        }
    }
}