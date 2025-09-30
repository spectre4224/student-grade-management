import java.util.Scanner;
import java.util.ArrayList;

/**
 * Main class for Student Grade Management System
 * Provides a menu-driven interface to manage student records
 */
public class StudentGradeManagement {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     WELCOME TO STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));
        
        boolean running = true;
        
        while (running) {
            displayMenu();
            int choice = getValidChoice();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    displayStatistics();
                    break;
                case 5:
                    running = false;
                    System.out.println("\nThank you for using Student Grade Management System!");
                    System.out.println("Goodbye!\n");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please try again.\n");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Display the main menu
     */
    private static void displayMenu() {
        System.out.println("\n" + "-".repeat(60));
        System.out.println("                    MAIN MENU");
        System.out.println("-".repeat(60));
        System.out.println("1. Add New Student");
        System.out.println("2. Display All Students");
        System.out.println("3. Search Student by Name");
        System.out.println("4. Display Class Statistics");
        System.out.println("5. Exit");
        System.out.println("-".repeat(60));
        System.out.print("Enter your choice (1-5): ");
    }
    
    /**
     * Get valid menu choice from user
     */
    private static int getValidChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    /**
     * Add a new student to the system
     */
    private static void addStudent() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                  ADD NEW STUDENT");
        System.out.println("=".repeat(60));
        
        // Get student name
        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        
        if (name.isEmpty()) {
            System.out.println("\nError: Name cannot be empty!");
            return;
        }
        
        // Get marks for 3 subjects
        double[] marks = new double[3];
        String[] subjects = {"Subject 1", "Subject 2", "Subject 3"};
        
        for (int i = 0; i < 3; i++) {
            marks[i] = getValidMarks(subjects[i]);
            if (marks[i] == -1) {
                System.out.println("\nStudent addition cancelled due to invalid input.");
                return;
            }
        }
        
        // Create student object and add to list
        Student student = new Student(name, marks);
        students.add(student);
        
        System.out.println("\n✓ Student added successfully!");
        student.displayReport();
    }
    
    /**
     * Get valid marks from user with validation
     */
    private static double getValidMarks(String subject) {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter marks for " + subject + " (0-100): ");
            try {
                double marks = Double.parseDouble(scanner.nextLine());
                if (marks >= 0 && marks <= 100) {
                    return marks;
                } else {
                    System.out.println("  Error: Marks must be between 0 and 100!");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Error: Please enter a valid number!");
            }
            attempts++;
        }
        System.out.println("  Too many invalid attempts!");
        return -1;
    }
    
    /**
     * Display all students in the system
     */
    private static void displayAllStudents() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              ALL STUDENT RECORDS");
        System.out.println("=".repeat(60));
        
        if (students.isEmpty()) {
            System.out.println("\nNo students found in the system.");
            System.out.println("Please add students first using option 1.\n");
            return;
        }
        
        System.out.println("\nTotal Students: " + students.size());
        
        for (int i = 0; i < students.size(); i++) {
            System.out.println("\n[Student #" + (i + 1) + "]");
            students.get(i).displayReport();
        }
    }
    
    /**
     * Search for a student by name
     */
    private static void searchStudent() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("                 SEARCH STUDENT");
        System.out.println("=".repeat(60));
        
        if (students.isEmpty()) {
            System.out.println("\nNo students found in the system.");
            return;
        }
        
        System.out.print("Enter student name to search: ");
        String searchName = scanner.nextLine().trim().toLowerCase();
        
        boolean found = false;
        for (Student student : students) {
            if (student.getName().toLowerCase().contains(searchName)) {
                student.displayReport();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("\nNo student found with name containing: " + searchName);
        }
    }
    
    /**
     * Display class statistics
     */
    private static void displayStatistics() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("              CLASS STATISTICS");
        System.out.println("=".repeat(60));
        
        if (students.isEmpty()) {
            System.out.println("\nNo students found in the system.");
            return;
        }
        
        // Calculate statistics
        double totalAverage = 0;
        double highestAverage = Double.MIN_VALUE;
        double lowestAverage = Double.MAX_VALUE;
        Student topStudent = null;
        
        int gradeA = 0, gradeB = 0, gradeC = 0, gradeD = 0, gradeFail = 0;
        
        for (Student student : students) {
            double avg = student.getAverage();
            totalAverage += avg;
            
            if (avg > highestAverage) {
                highestAverage = avg;
                topStudent = student;
            }
            
            if (avg < lowestAverage) {
                lowestAverage = avg;
            }
            
            // Count grades
            switch (student.getGrade()) {
                case "A": gradeA++; break;
                case "B": gradeB++; break;
                case "C": gradeC++; break;
                case "D": gradeD++; break;
                case "Fail": gradeFail++; break;
            }
        }
        
        double classAverage = totalAverage / students.size();
        
        // Display statistics
        System.out.println("\nTotal Students: " + students.size());
        System.out.printf("Class Average: %.2f\n", classAverage);
        System.out.printf("Highest Average: %.2f\n", highestAverage);
        System.out.printf("Lowest Average: %.2f\n", lowestAverage);
        
        if (topStudent != null) {
            System.out.println("\nTop Performer: " + topStudent.getName() + 
                             " (Grade: " + topStudent.getGrade() + ")");
        }
        
        System.out.println("\n" + "-".repeat(60));
        System.out.println("Grade Distribution:");
        System.out.println("-".repeat(60));
        System.out.println("Grade A: " + gradeA + " students");
        System.out.println("Grade B: " + gradeB + " students");
        System.out.println("Grade C: " + gradeC + " students");
        System.out.println("Grade D: " + gradeD + " students");
        System.out.println("Failed:  " + gradeFail + " students");
        System.out.println("=".repeat(60));
    }
}