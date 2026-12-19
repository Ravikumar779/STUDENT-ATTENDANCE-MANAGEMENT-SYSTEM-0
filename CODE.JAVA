import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class Student {
    String roll;
    String name;
    int total;
    int present;

    Student(String roll, String name, int total, int present) {
        this.roll = roll;
        this.name = name;
        this.total = total;
        this.present = present;
    }

    double pct() {
        return total == 0 ? 0.0 : (present * 100.0) / total;
    }

    void display() {
        System.out.printf("%-10s %-18s %-8d %-8d %.2f%%%n",
                roll, name, total, present, pct());
    }
}

public class Main {
    static final List<Student> students = new ArrayList<>();
    static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Attendance Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. Search by Name");
            System.out.println("4. Attendance Report");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    markAttendance();
                    break;
                case "3":
                    searchName();
                    break;
                case "4":
                    report();
                    break;
                case "5":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        System.out.print("Roll: ");
        String roll = sc.nextLine().trim();
        if (roll.isEmpty()) {
            System.out.println("Roll cannot be empty!");
            return;
        }
        for (Student s : students) {
            if (s.roll.equalsIgnoreCase(roll)) {
                System.out.println("Student with this roll already exists!");
                return;
            }
        }

        System.out.print("Name: ");
        String name = sc.nextLine().trim();

        int total = readInt("Total classes so far (0 if new): ");
        int present = readInt("Present classes so far (0 if new): ");
        if (total < 0 || present < 0 || present > total) {
            System.out.println("Invalid class counts!");
            return;
        }

        students.add(new Student(roll, name, total, present));
        System.out.println("Added successfully.");
    }

    static void markAttendance() {
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.print("Roll: ");
        String roll = sc.nextLine().trim();
        Student target = null;
        for (Student s : students) {
            if (s.roll.equalsIgnoreCase(roll)) {
                target = s;
                break;
            }
        }

        if (target == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Present? (y/n): ");
        String ans = sc.nextLine().trim().toLowerCase();
        target.total++;
        if (ans.equals("y") || ans.equals("yes")) {
            target.present++;
        }
        System.out.printf("Updated %s (%s): %.2f%%%n", target.roll, target.name, target.pct());
    }

    static void searchName() {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        List<Student> matches = students.stream()
                .filter(s -> s.name.equalsIgnoreCase(name))
                .collect(Collectors.toList());

        if (matches.isEmpty()) {
            System.out.println("Not found!");
            return;
        }

        header();
        matches.forEach(Student::display);
    }

    static void report() {
        if (students.isEmpty()) {
            System.out.println("No records!");
            return;
        }

        header();
        int eligible = 0;
        for (Student s : students) {
            s.display();
            if (s.pct() >= 75) {
                eligible++;
            }
        }
        System.out.printf("%nTotal: %d | >=75%%: %d | <75%%: %d%n",
                students.size(), eligible, students.size() - eligible);
    }

    static void header() {
        System.out.printf("%-10s %-18s %-8s %-8s %s%n",
                "Roll", "Name", "Total", "Present", "Pct");
        System.out.println("----------------------------------------------------");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number!");
            }
        }
    }
}
