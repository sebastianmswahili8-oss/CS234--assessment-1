import java.util.Scanner;

public class GradeTracker {

    // Method 1: Get grade
    public static char getGrade(int score) {
        if (score >= 90) return 'A';
        else if (score >= 80) return 'B';
        else if (score >= 70) return 'C';
        else if (score >= 60) return 'D';
        else return 'F';
    }

    // Method 2: Get status
    public static String getStatus(int score) {
        if (score >= 60) return "Pass";
        else return "FAIL";
    }

    // Method 3: Calculate average
    public static double calculateAverage(int[] scores) {
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += scores[i];
        }
        return (double) sum / scores.length;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students (1-10): ");
        int count = input.nextInt();

        int[] scores = new int[count];

        // FOR LOOP: input scores
        for (int i = 0; i < count; i++) {
            System.out.print("Enter score for Student " + (i + 1) + ": ");
            scores[i] = input.nextInt();
        }

        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;

        System.out.println("============================================");
        System.out.println("          CS 234 — GRADE REPORT");
        System.out.println("============================================");
        System.out.printf("%-12s %-8s %-8s %-8s\n", "Student", "Score", "Grade", "Status");
        System.out.println("--------------------------------------------");

        // FOR LOOP: process + print
        for (int i = 0; i < count; i++) {
            char grade = getGrade(scores[i]);
            String status = getStatus(scores[i]);

            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 60) passCount++;

            System.out.printf("%-12s %-8d %-8c %-8s\n",
                    "Student " + (i + 1),
                    scores[i],
                    grade,
                    status);
        }

        double average = calculateAverage(scores);

        System.out.println("============================================");
        System.out.printf("Class Average  :  %.2f\n", average);
        System.out.printf("Highest Score  :  %d\n", highest);
        System.out.printf("Lowest Score   :  %d\n", lowest);
        System.out.printf("Students Passing:  %d / %d\n", passCount, count);
        System.out.println("============================================");

        input.close();
    }
}
