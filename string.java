
import java.util.Scanner;

public class string {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String str = scan.nextLine();

        String reverse = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reverse += str.charAt(i);
        }

        System.out.println("Reverse: " + reverse);

        if (str.equalsIgnoreCase(reverse)) {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not Palindrome");
        }

        char ch = scan.next().charAt(0);

        int count = 0;

        for (int i = 0; i < str.length(); i++) {

            if (str.charAt(i) == ch) {
                count++;
            }

        }

        System.out.println("Occurrence of " + ch + " = " + count);

        scan.close();
    }
}
