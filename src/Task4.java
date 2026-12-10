import java.util.ArrayList;
import java.util.Scanner;
public class Task4 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Double> list = new ArrayList<>();

        int quan = in.nextInt();
        int negativeCount = 0;
        double sum = 0;

        for (int i = 1; i <= quan; i++) {
            double num = in.nextDouble();
            list.add(num);
            if(num < 0) {
                negativeCount++;
                sum += num;
            }
        }
        System.out.printf("%d %.2f%n", negativeCount, sum);
    }
}