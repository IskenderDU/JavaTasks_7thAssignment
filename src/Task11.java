import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> nums = new ArrayList<>();

        if (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                String[] parts = line.split(" ");
                for (int i = 0; i < parts.length; i++) {
                    if (!parts[i].isEmpty()) {
                        nums.add(Integer.parseInt(parts[i]));
                    }
                }
            }
        }

        Collections.sort(nums);

        for (int i = 0; i < nums.size(); i++) {
            System.out.print(nums.get(i));
            if (i < nums.size() - 1) {
                System.out.print(" ");
            }
        }
    }
}