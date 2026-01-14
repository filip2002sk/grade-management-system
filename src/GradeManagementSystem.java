import java.util.Scanner;

public class GradeManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Asks for number of students
        System.out.print("Enter number of students: ");
        int studentCount = readPositiveInt(scanner); // Must be a positive number

        // Arrays to store student data
        String[] names = new String[studentCount]; // Student names
        int[][] grades = new int[studentCount][]; // Grades for each student
        double[] averages = new double[studentCount]; // Average grade for each student

        // Loop for entering data for each student
        for (int i = 0; i < studentCount; i++) {
            System.out.println("\nStudent " + (i + 1));

            // Reads student name
            System.out.print("Name: ");
            names[i] = scanner.next();

            // Reads number of subjects
            System.out.print("Number of subjects: ");
            int subjectCount = readPositiveInt(scanner); // Must be a positive number

            // Creates array for grades of current student
            grades[i] = new int[subjectCount];

            int sum = 0; // Used to calculate average

            // Reads grades
            for (int j = 0; j < subjectCount; j++) {
                System.out.print("Grade for subject " + (j + 1) + ": ");

                grades[i][j] = readGrade(scanner); // Grade must be between 1 and 5
                sum += grades[i][j]; // Adds grade to sum
            }

            // Calculates average grade
            averages[i] = (double) sum / subjectCount;
        }

        // Displays average grades for all students
        System.out.println("\n--- STUDENT AVERAGES ---");

        for (int i = 0; i < studentCount; i++) {
            System.out.printf("%s: %.2f%n", names[i], averages[i]);
        }

        // Finds student with the highest average
        int bestIndex = 0; // Index of best student

        for (int i = 1; i < studentCount; i++) {
            if (averages[i] > averages[bestIndex]) {
                bestIndex = i;
            }
        }

        // Displays best student
        System.out.println("\nBest student: " + names[bestIndex] + " (average: " + String.format("%.2f", averages[bestIndex]) + ")");

        // Searches for a student by name
        while (true) {
            System.out.print("\nEnter student name to display grades (or 'stop' to exit): ");

            String searchName = scanner.next();

            // Checks for stop condition
            if (searchName.equalsIgnoreCase("stop")) {
                System.out.println("Search ended!");
                break;
            }

            boolean found = false; // Resets for each search

            // Loop through students
            for (int i = 0; i < studentCount; i++) {
                // Compares names (case-insensitive)
                if (names[i].equalsIgnoreCase(searchName)) {
                    // Displays grades of the found student
                    System.out.print("Grades: ");
                    for (int grade : grades[i]) {
                        System.out.print(grade + " ");
                    }

                    System.out.println();

                    found = true;
                    break;
                }
            }

            // If student was not found
            if (!found) {
                System.out.println("Student not found!");
            }
        }
    }

    // Method that reads a positive integer
    private static int readPositiveInt(Scanner scanner) {
        int value;

        while (true) {
            if (scanner.hasNextInt()) { // Checks if input is an integer
                value = scanner.nextInt();
                if (value > 0) { // Checks if integer is positive
                    return value;
                }
            } else {
                scanner.next(); // Removes invalid input
            }

            System.out.print("Enter a positive integer: ");
        }
    }

    // Method that reads a valid grade (1-5)
    private static int readGrade(Scanner scanner) {
        int grade;

        while (true) {
            if (scanner.hasNextInt()) { // Checks if input is an integer
                grade = scanner.nextInt();
                if (grade >= 1 && grade <= 5) { // Valid grade range
                    return grade;
                }
            } else {
                scanner.next(); // Removes invalid input
            }

            System.out.print("Enter a grade from 1 to 5: ");
        }
    }
}