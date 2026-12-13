import java.util.ArrayList;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Integer> nums = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            nums.add(sc.nextInt());
        }

        for (int i = nums.size() - 1; i >= 0; i--) {
            System.out.print(nums.get(i));
            if (i > 0) {
                System.out.print(" ");
            }
        }
    }
}