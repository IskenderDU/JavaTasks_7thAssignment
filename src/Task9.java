import java.util.ArrayList;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> positives = new ArrayList<>();

        while (true) {
            int x = sc.nextInt();
            if (x == 0) {
                break;
            }
            if (x > 0) {
                positives.add(x);
            }
        }

        for (int i = positives.size() - 1; i >= 0; i--) {
            System.out.print(positives.get(i));
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}