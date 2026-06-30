
import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    // Class to hold each student's data
    static class Student {
        String name;
        double[] marks;
        double average;
        double highest;
        double lowest;

        Student(String name, double[] marks) {
            this.name = name;
            this.marks = marks;
            calculateStats();
        }

        void calculateStats() {
            double sum = 0;
            highest = marks[0];
            lowest = marks[0];

            for (double m : marks) {
                sum += m;
                if (m > highest) highest = m;
                if (m < lowest) lowest = m;
            }
            average = sum / marks.length;
        }
    }

    static ArrayList<Student> studentList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Summary Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showSummaryReport();
                    break;
                case 3:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 3);

        scanner.close();
    }

    // Add a new student with subject marks
    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter number of subjects: ");
        int numSubjects = readInt();

        double[] marks = new double[numSubjects];

        for (int i = 0; i < numSubjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = readDouble();
        }

        Student student = new Student(name, marks);
        studentList.add(student);

        System.out.println("Student added successfully!");
        System.out.printf("Average: %.2f | Highest: %.2f | Lowest: %.2f%n",
                student.average, student.highest, student.lowest);
    }

    // Display summary report for all students
    static void showSummaryReport() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found. Please add a student first.");
            return;
        }

        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.printf("%-15s %-10s %-10s %-10s%n", "Name", "Average", "Highest", "Lowest");
        System.out.println("---------------------------------------------");

        for (Student s : studentList) {
            System.out.printf("%-15s %-10.2f %-10.2f %-10.2f%n",
                    s.name, s.average, s.highest, s.lowest);
        }

        // Class-wide stats
        double classTotal = 0;
        double classHighest = studentList.get(0).highest;
        double classLowest = studentList.get(0).lowest;

        for (Student s : studentList) {
            classTotal += s.average;
            if (s.highest > classHighest) classHighest = s.highest;
            if (s.lowest < classLowest) classLowest = s.lowest;
        }

        double classAverage = classTotal / studentList.size();

        System.out.println("---------------------------------------------");
        System.out.printf("Class Average: %.2f%n", classAverage);
        System.out.printf("Class Highest Score: %.2f%n", classHighest);
        System.out.printf("Class Lowest Score: %.2f%n", classLowest);
    }

    // Safe integer input
    static int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // clear leftover newline
        return value;
    }

    // Safe double input
    static double readDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid input. Please enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine(); // clear leftover newline
        return value;
    }
}
    

