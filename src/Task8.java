import java.util.ArrayList;
import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            nums.add(sc.nextInt());
        }

        int minVal = nums.get(0);
        for (int i = 1; i < nums.size(); i++) {
            if (nums.get(i) < minVal) {
                minVal = nums.get(i);
            }
        }

        int origMin = minVal / 2;

        for (int i = 0; i < nums.size(); i++) {
            int restored = nums.get(i) - origMin;
            System.out.print(restored);
            if (i < nums.size() - 1) {
                System.out.print(" ");
            }
        }
    }
}