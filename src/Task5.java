import java.util.ArrayList;
import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        int quan = in.nextInt();

        for (int i = 1; i <= quan; i++) {
            int num = in.nextInt();
            list.add(num);
        }
        System.out.print(list.get(list.size() - 1));
        for (int i = 0; i < list.size() - 1; i++) {
            System.out.print(" " + list.get(i));
        }
    }
}