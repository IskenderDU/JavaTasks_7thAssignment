import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<String> words = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            words.add(sc.next());
        }

        Collections.sort(words);

        for (int i = 0; i < words.size(); i++) {
            System.out.println(words.get(i));
        }
    }
}