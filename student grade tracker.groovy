import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentMarks = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1));

            System.out.print("Student Name: ");
            String name = sc.nextLine();

            System.out.print("Student Mark: ");
            int mark = sc.nextInt();
            sc.nextLine(); // consume newline

            studentNames.add(name);
            studentMarks.add(mark);
        }

        // Initialize calculations
        int total = 0;
        int highest = studentMarks.get(0);
        int lowest = studentMarks.get(0);

        for (int mark : studentMarks) {
            total += mark;

            if (mark > highest) {
                highest = mark;
            }

            if (mark < lowest) {
                lowest = mark;
            }
        }

        double average = (double) total / n;

        // Display summary report
        System.out.println("\n===== STUDENT SUMMARY REPORT =====");
        System.out.println("Name\t\tMark");

        for (int i = 0; i < n; i++) {
            System.out.println(studentNames.get(i) + "\t\t" + studentMarks.get(i));
        }

        System.out.println("\nAverage Mark: " + average);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Lowest Mark: " + lowest);

        sc.close();
    }
}