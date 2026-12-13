import java.util.ArrayList;
import java.util.Scanner;

public class Task15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ArrayList<Long> coords = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            coords.add(sc.nextLong());
        }

        long minDist = -1;
        int idx1 = -1;
        int idx2 = -1;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long dist = Math.abs(coords.get(i) - coords.get(j));
                if (minDist == -1 || dist < minDist) {
                    minDist = dist;
                    idx1 = i + 1;
                    idx2 = j + 1;
                }
            }
        }

        System.out.println(minDist);
        System.out.println(idx1 + " " + idx2);
    }
}