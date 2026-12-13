import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String word = sc.next();
            if (word.length() >= 4) {
                words.add(word);
            }
        }

        Collections.sort(words);

        for (int i = 0; i < words.size(); i++) {
            System.out.print(words.get(i));
            if (i < words.size() - 1) {
                System.out.print(" ");
            }
        }
    }
}