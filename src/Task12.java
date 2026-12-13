import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            if (x % 2 != 0) {
                odd.add(x);
            } else {
                even.add(x);
            }
        }

        Collections.sort(odd);
        Collections.sort(even);
        Collections.reverse(even);

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < odd.size(); i++) {
            result.add(odd.get(i));
        }
        for (int i = 0; i < even.size(); i++) {
            result.add(even.get(i));
        }

        for (int i = 0; i < result.size(); i++) {
            System.out.print(result.get(i));
            if (i < result.size() - 1) {
                System.out.print(" ");
            }
        }
    }
}