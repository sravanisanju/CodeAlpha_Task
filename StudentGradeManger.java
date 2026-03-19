import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Student {
    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeManager {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        addStudents(scanner, students);

        if (students.size() == 0) {
            System.out.println("No student data entered.");
            return;
        }

        double average = calculateAverage(students);
        double highest = findHighest(students);
        double lowest = findLowest(students);

        displayReport(students, average, highest, lowest);

        scanner.close();
    }

    public static void addStudents(Scanner scanner, ArrayList<Student> students) {

        int n = 0;

        while (true) {
            try {
                System.out.print("Enter number of students: ");
                n = scanner.nextInt();
                scanner.nextLine();

                if (n <= 0) {
                    System.out.println("Please enter a positive number.");
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Enter the correct details.");
                scanner.nextLine();
            }
        }

        for (int i = 0; i < n; i++) {

            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter name: ");
            String name = scanner.nextLine();

            double grade;

            while (true) {
                try {
                    System.out.print("Enter grade: ");
                    grade = scanner.nextDouble();
                    scanner.nextLine();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Enter grade between 0 and 100.");
                        continue;
                    }
                    break;

                } catch (InputMismatchException e) {
                    System.out.println("Enter a valid number.");
                    scanner.nextLine();
                }
            }

            students.add(new Student(name, grade));
        }
    }

    public static double calculateAverage(ArrayList<Student> students) {

        double total = 0;

        for (Student s : students) {
            total += s.grade;
        }

        return total / students.size();
    }

    public static double findHighest(ArrayList<Student> students) {

        double highest = students.get(0).grade;

        for (Student s : students) {
            if (s.grade > highest) {
                highest = s.grade;
            }
        }

        return highest;
    }

    public static double findLowest(ArrayList<Student> students) {

        double lowest = students.get(0).grade;

        for (Student s : students) {
            if (s.grade < lowest) {
                lowest = s.grade;
            }
        }

        return lowest;
    }

    public static void displayReport(ArrayList<Student> students, double avg, double high, double low) {

        System.out.println("\n===== STUDENT SUMMARY REPORT =====");

        for (Student s : students) {
            System.out.println("Name: " + s.name + " | Grade: " + s.grade);
        }

        System.out.println("\nClass Statistics");
        System.out.println("Average Score: " + avg);
        System.out.println("Highest Score: " + high);
        System.out.println("Lowest Score: " + low);
    }
}