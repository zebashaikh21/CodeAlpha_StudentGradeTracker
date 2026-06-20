import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class StudentGradeTracker {

    static class Student {
        String name;
        ArrayList<Double> grades;

        Student(String name) {
            this.name = name;
            this.grades = new ArrayList<>();
        }

        void addGrade(double grade) {
            grades.add(grade);
        }

        double getAverage() {
            if (grades.isEmpty()) return 0;
            double sum = 0;
            for (double g : grades) sum += g;
            return sum / grades.size();
        }

        double getHighest() {
            return grades.isEmpty() ? 0 : Collections.max(grades);
        }

        double getLowest() {
            return grades.isEmpty() ? 0 : Collections.min(grades);
        }

        String getLetterGrade(double avg) {
            if (avg >= 90) return "A";
            else if (avg >= 80) return "B";
            else if (avg >= 70) return "C";
            else if (avg >= 60) return "D";
            else return "F";
        }

        void printReport() {
            double avg = getAverage();
            System.out.printf("%-20s | Avg: %6.2f (%s) | High: %6.2f | Low: %6.2f | Grades: %s%n",
                    name, avg, getLetterGrade(avg), getHighest(), getLowest(), grades);
        }
    }

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("        STUDENT GRADE TRACKER SYSTEM         ");
        System.out.println("==============================================");

        int choice;
        do {
            printMenu();
            System.out.print("Enter choice: ");
            choice = Integer.parseInt(sc.nextLine().trim());
            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addGrade();
                case 3 -> viewStudent();
                case 4 -> printSummaryReport();
                case 5 -> printClassStats();
                case 6 -> System.out.println("Exiting... Goodbye!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    static void printMenu() {
        System.out.println("\n------ MENU ------");
        System.out.println("1. Add Student");
        System.out.println("2. Add Grade to Student");
        System.out.println("3. View Student Report");
        System.out.println("4. Summary Report (All Students)");
        System.out.println("5. Class Statistics");
        System.out.println("6. Exit");
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) {
                System.out.println("Student already exists.");
                return;
            }
        }
        students.add(new Student(name));
        System.out.println("Student \"" + name + "\" added successfully.");
    }

    static void addGrade() {
        Student s = findStudent();
        if (s == null) return;
        System.out.print("Enter grade (0-100): ");
        double grade = Double.parseDouble(sc.nextLine().trim());
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade. Must be between 0 and 100.");
            return;
        }
        s.addGrade(grade);
        System.out.printf("Grade %.2f added to %s.%n", grade, s.name);
    }

    static void viewStudent() {
        Student s = findStudent();
        if (s == null) return;
        if (s.grades.isEmpty()) {
            System.out.println("No grades recorded for " + s.name);
            return;
        }
        System.out.println("\n--- Report for " + s.name + " ---");
        s.printReport();
    }

    static void printSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n============================================================");
        System.out.println("                  FULL SUMMARY REPORT                      ");
        System.out.println("============================================================");
        System.out.printf("%-20s | %-14s | %-12s | %-10s | Grades%n",
                "Name", "Average (Grade)", "Highest", "Lowest");
        System.out.println("------------------------------------------------------------");
        for (Student s : students) {
            if (!s.grades.isEmpty()) s.printReport();
            else System.out.printf("%-20s | No grades entered%n", s.name);
        }
        System.out.println("============================================================");
    }

    static void printClassStats() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        double classHigh = Double.MIN_VALUE, classLow = Double.MAX_VALUE, classSum = 0;
        int count = 0;
        Student topStudent = null, bottomStudent = null;

        for (Student s : students) {
            if (s.grades.isEmpty()) continue;
            double avg = s.getAverage();
            classSum += avg;
            count++;
            if (avg > classHigh) { classHigh = avg; topStudent = s; }
            if (avg < classLow)  { classLow  = avg; bottomStudent = s; }
        }

        if (count == 0) {
            System.out.println("No grades recorded yet.");
            return;
        }

        System.out.println("\n--- CLASS STATISTICS ---");
        System.out.printf("Total Students with Grades : %d%n", count);
        System.out.printf("Class Average              : %.2f%n", classSum / count);
        System.out.printf("Highest Average            : %.2f (%s)%n", classHigh,
                topStudent != null ? topStudent.name : "N/A");
        System.out.printf("Lowest Average             : %.2f (%s)%n", classLow,
                bottomStudent != null ? bottomStudent.name : "N/A");
    }

    static Student findStudent() {
        if (students.isEmpty()) {
            System.out.println("No students added yet.");
            return null;
        }
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();
        for (Student s : students) {
            if (s.name.equalsIgnoreCase(name)) return s;
        }
        System.out.println("Student \"" + name + "\" not found.");
        return null;
    }
}