import java.util.ArrayList;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        int n = in.nextInt();

        for (int i = 1; i <= n; i++) {
            int a = in.nextInt();
            if (a > 0) {
                list.add(a);
            }
            else if (a < 0) {
                a = 0;
                list.add(a);
            }
            System.out.print(a + " ");
        }
    }
}