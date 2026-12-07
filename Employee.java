
import java.util.Scanner;

public class Employee {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        double sales = scan.nextDouble();
        double attendance = scan.nextDouble();

        if (sales >= 95) {

            if (attendance == 100) {
                System.out.println("Bonus = 60%");
            }
            else if (attendance >= 90) {
                System.out.println("Bonus = 40%");
            }
            else {
                System.out.println("Bonus = 5%");
            }

        }
        else if (sales >= 80) {

            if (attendance == 100) {
                System.out.println("Bonus = 40%");
            }
            else if (attendance >= 90) {
                System.out.println("Bonus = 20%");
            }
            else {
                System.out.println("Bonus = 5%");
            }

        }
        else {
            System.out.println("Bonus = 5%");
        }

        scan.close();
    }
}

