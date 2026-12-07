
import java.util.Scanner;

public class Average {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        double arr[] = new double[n];

        double sum = 0;

        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextDouble();
            sum += arr[i];
        }

        double average = sum / n;

        System.out.println(average);

        scan.close();
    }
}
