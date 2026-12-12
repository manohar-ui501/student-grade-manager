import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class StudentGradeManager {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final List<Student> students = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 1, 5);
            switch (choice) {
                case 1: addStudent(); break;
                case 2: printReport(); break;
                case 3: printTopper(); break;
                case 4: searchByRollNumber(); break;
                default:
                    running = false;
                    System.out.println("Goodbye!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Student Grade Manager ===");
        System.out.println("1. Add student");
        System.out.println("2. Print report table");
        System.out.println("3. Show class topper");
        System.out.println("4. Search by roll number");
        System.out.println("5. Exit");
    }

    
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static boolean rollExists(int roll) {
        for (Student s : students) {
            if (s.getRollNumber() == roll) return true;
        }
        return false;
    }

    private static void addStudent() {
        String name;
        do {
            System.out.print("Name: ");
            name = SCANNER.nextLine().trim();
            if (name.isEmpty()) System.out.println("Name cannot be empty.");
        } while (name.isEmpty());

        int roll;
        while (true) {
            roll = readInt("Roll number: ", 1, Integer.MAX_VALUE);
            if (rollExists(roll)) {
                System.out.println("Roll number " + roll + " already exists. Try another.");
            } else {
                break;
            }
        }

        int[] marks = new int[Student.SUBJECT_COUNT];
        for (int i = 0; i < marks.length; i++) {
            marks[i] = readInt("Marks for subject " + (i + 1) + " (0-100): ", 0, 100);
        }
        students.add(new Student(name, roll, marks));
        System.out.println("Student added.");
    }

    private static void printReport() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        String line = "+------+----------------------+-------+------------+-------+";
        System.out.println(line);
        System.out.printf("| %-4s | %-20s | %5s | %10s | %-5s |%n",
                "Roll", "Name", "Total", "Percentage", "Grade");
        System.out.println(line);
        for (Student s : students) {
            System.out.printf("| %-4d | %-20s | %5d | %9.2f%% | %-5s |%n",
                    s.getRollNumber(), s.getName(), s.calculateTotal(),
                    s.calculatePercentage(), s.calculateGrade());
        }
        System.out.println(line);
    }

    private static void printTopper() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.calculateTotal() > topper.calculateTotal()) topper = s;
        }
        System.out.printf("Class topper: %s (Roll %d) - %d marks, %.2f%%, Grade %s%n",
                topper.getName(), topper.getRollNumber(), topper.calculateTotal(),
                topper.calculatePercentage(), topper.calculateGrade());
    }

    private static void searchByRollNumber() {
        int roll = readInt("Enter roll number to search: ", 1, Integer.MAX_VALUE);
        for (Student s : students) {
            if (s.getRollNumber() == roll) {
                System.out.printf("Found: %s | Total %d | %.2f%% | Grade %s%n",
                        s.getName(), s.calculateTotal(), s.calculatePercentage(), s.calculateGrade());
                return;
            }
        }
        System.out.println("No student with roll number " + roll + ".");
    }
}