import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] marks = new int[n];
        int total = 0, highest = Integer.MIN_VALUE, lowest = Integer.MAX_VALUE;
        int passed = 0, failed = 0;
        for (int i = 0; i < n; i++) {
            System.out.print("Enter marks of student " + (i + 1) + " (out of 100): ");
            marks[i] = sc.nextInt();
            total += marks[i];
            if (marks[i] > highest) highest = marks[i];
            if (marks[i] < lowest) lowest = marks[i];
            if (marks[i] >= 40) passed++;
            else failed++;
        }
        System.out.println("\n----- Result -----");
        System.out.println("Total marks   : " + total);
        System.out.printf("Average marks : %.2f%n", (double) total / n);
        System.out.println("Highest marks : " + highest);
        System.out.println("Lowest marks  : " + lowest);
        System.out.println("Passed        : " + passed);
        System.out.println("Failed        : " + failed);
        System.out.println("\nGrades:");
        for (int i = 0; i < n; i++) {
            String grade;
            int m = marks[i];
            if (m >= 90) grade = "A";
            else if (m >= 75) grade = "B";
            else if (m >= 60) grade = "C";
            else if (m >= 40) grade = "D";
            else grade = "Fail";
            System.out.println("Student " + (i + 1) + " : " + grade);
        }
        sc.close();
    }
}
