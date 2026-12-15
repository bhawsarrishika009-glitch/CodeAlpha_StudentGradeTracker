import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static class Student {
        String name;
        double marks;

        Student(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static double readMarks() {
        while (true) {
            System.out.print("Enter marks (0-100): ");
            try {
                double m = Double.parseDouble(sc.nextLine().trim());
                if (m >= 0 && m <= 100) {
                    return m;
                }
                System.out.println("Marks must be between 0 and 100.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }
        double marks = readMarks();
        students.add(new Student(name, marks));
        System.out.println("Student added.");
    }

    static String grade(double m) {
        if (m >= 90) return "A+";
        if (m >= 80) return "A";
        if (m >= 70) return "B";
        if (m >= 60) return "C";
        if (m >= 50) return "D";
        return "F";
    }

    static void showReport() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return;
        }

        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        System.out.println("\n----- Summary Report -----");
        System.out.printf("%-4s %-15s %-8s %-6s%n", "No.", "Name", "Marks", "Grade");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
            System.out.printf("%-4d %-15s %-8.2f %-6s%n",
                    i + 1, s.name, s.marks, grade(s.marks));
            total += s.marks;
            if (s.marks > highest.marks) highest = s;
            if (s.marks < lowest.marks) lowest = s;
        }

        System.out.println("--------------------------");
        System.out.printf("Total students : %d%n", students.size());
        System.out.printf("Average score  : %.2f%n", total / students.size());
        System.out.printf("Highest score  : %.2f (%s)%n", highest.marks, highest.name);
        System.out.printf("Lowest score   : %.2f (%s)%n", lowest.marks, lowest.name);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add student");
            System.out.println("2. View summary report");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("1")) {
                addStudent();
            } else if (choice.equals("2")) {
                showReport();
            } else if (choice.equals("3")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}
