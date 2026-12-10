import java.util.ArrayList;
import java.util.Scanner;
public class Task3 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> first = new ArrayList<>();
        ArrayList<Integer> second = new ArrayList<>();



        int firstRow = in.nextInt();
        int secondRow = in.nextInt();
        String merge = "";

        for (int i = 1; i <= firstRow; i++) {
            int num = in.nextInt();
            first.add(num);
            merge += num + " ";
        }
        for (int i = 1; i <= secondRow; i++) {
            int num = in.nextInt();
            second.add(num);
            merge += num + " ";
        }
        first.addAll(second);
        System.out.println(merge);
    }
}
