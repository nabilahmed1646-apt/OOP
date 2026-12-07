
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int a = scan.nextInt();
        int b = scan.nextInt();

        char ch = scan.next().charAt(0);

        if (ch == '+') {
            System.out.println(a + b);
        }
        else if (ch == '-') {
            System.out.println(a - b);
        }
        else if (ch == '*') {
            System.out.println(a * b);
        }
        else if (ch == '/') {
            if (b != 0) {
                System.out.println(a / b);
            }
            else {
                System.out.println("Cannot divide by zero");
            }
        }

        scan.close();
    }
}

