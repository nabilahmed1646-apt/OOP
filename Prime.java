
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int n = scan.nextInt();

        boolean prime = true;

        if (n <= 1) {
            prime = false;
        }
        else {

            for (int i = 2; i < n; i++) {

                if (n % i == 0) {
                    prime = false;
                    break;
                }

            }

        }

        if (prime == true) {
            System.out.println("Prime Number");
        }
        else {
            System.out.println("Not Prime Number");
        }

        scan.close();
    }
}
