
import java.util.Scanner;

public class Medel {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        double grade = scan.nextDouble();
        boolean completed = scan.nextBoolean();

        if (grade >= 3.5) {

            if (completed == true) {
                System.out.println("Student gets Medal");
            }
            else {
                System.out.println("Semester not completed");
            }

        }
        else {
            System.out.println("Student does not get Medal");
        }

        scan.close();
    }
}

