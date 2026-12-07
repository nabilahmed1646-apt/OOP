public class Cgpa {
    public static void main(String[] args) {
        String[] students = {"Karim", "Rahim", "Nila", "Sumi", "Tanvir"};
        String[] subjects = {"Java", "Math", "Physics", "English", "Database"};

        double[] credits = {3, 3, 4, 2, 3};

        double[][] gradePoints = {
            {4.00, 3.75, 3.50, 4.00, 3.75},
            {3.50, 3.25, 3.00, 3.75, 3.50},
            {3.00, 2.75, 3.25, 3.00, 2.50},
            {4.00, 4.00, 3.75, 3.50, 4.00},
            {2.50, 3.00, 2.75, 3.25, 3.00}
        };

        double totalCredits = 0;
        for (int j = 0; j < credits.length; j++) {
            totalCredits += credits[j];
        }

        System.out.printf("%-12s", "Student");
        for (int j = 0; j < subjects.length; j++) {
            System.out.printf("%-12s", subjects[j] + "(" + (int) credits[j] + ")");
        }
        System.out.printf("%-8s%n", "CGPA");

        for (int i = 0; i < students.length; i++) {
            double weightedSum = 0;
            System.out.printf("%-12s", students[i]);
            for (int j = 0; j < subjects.length; j++) {
                weightedSum += gradePoints[i][j] * credits[j];
                System.out.printf("%-12.2f", gradePoints[i][j]);
            }
            double cgpa = weightedSum / totalCredits;
            System.out.printf("%-8.2f%n", cgpa);
        }
    }
}

