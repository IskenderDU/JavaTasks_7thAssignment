import java.util.ArrayList;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        int n = in.nextInt();
        int count = 0;

        for (int i = 1; i <= n; i++) {
            String word = in.next();
            list.add(word);
            char firstLetter = word.charAt(0);
            if (firstLetter == 'A') {
                count++;
            }
        }
        System.out.println(count);
        System.out.println(list);
    }
}