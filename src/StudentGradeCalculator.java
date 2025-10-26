import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int SUBJECTS = 5;
        double total = 0;

        System.out.println("=== Student Grade Calculator ===");
        for (int i = 1; i <= SUBJECTS; i++) {
            double mark;
            while (true) {
                System.out.print("Enter marks for subject " + i + " (0-100): ");
                if (!sc.hasNextDouble()) {
                    System.out.println("Please enter a number.");
                    sc.next();
                    continue;
                }
                mark = sc.nextDouble();
                if (mark < 0 || mark > 100) {
                    System.out.println("Marks must be between 0 and 100.");
                } else {
                    break;
                }
            }
            total += mark;
        }

        double average = total / SUBJECTS;
        String grade;

        if (average >= 90) grade = "A+";
        else if (average >= 80) grade = "A";
        else if (average >= 70) grade = "B";
        else if (average >= 60) grade = "C";
        else grade = "Fail";

        System.out.println("\nTotal Marks: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
