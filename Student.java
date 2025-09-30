/**
 * Student class to represent a student with name, marks, and grade information
 * Demonstrates object-oriented programming concepts including encapsulation and methods
 */
public class Student {
    // Instance variables
    private String name;
    private double[] marks;  // Array to store marks in 3 subjects
    private double average;
    private String grade;
    
    // Constructor to initialize student with name and marks
    public Student(String name, double[] marks) {
        this.name = name;
        this.marks = marks;
        this.average = calculateAverage();
        this.grade = calculateGrade();
    }
    
    /**
     * Calculate the average of marks in all subjects
     * @return average marks as a double
     */
    private double calculateAverage() {
        double sum = 0;
        for (double mark : marks) {
            sum += mark;
        }
        return sum / marks.length;
    }
    
    /**
     * Calculate grade based on average marks
     * Grading criteria:
     * A: 90-100
     * B: 75-89
     * C: 60-74
     * D: 50-59
     * Fail: Below 50
     * @return grade as a String
     */
    private String calculateGrade() {
        if (average >= 90) {
            return "A";
        } else if (average >= 75) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else if (average >= 50) {
            return "D";
        } else {
            return "Fail";
        }
    }
    
    /**
     * Display comprehensive student report with all details
     */
    public void displayReport() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           STUDENT GRADE REPORT");
        System.out.println("=".repeat(50));
        System.out.println("Student Name: " + name);
        System.out.println("-".repeat(50));
        
        // Display marks for each subject
        System.out.println("Subject-wise Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.printf("  Subject %d: %.2f\n", (i + 1), marks[i]);
        }
        
        System.out.println("-".repeat(50));
        System.out.printf("Average Marks: %.2f\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("=".repeat(50));
        
        // Display performance message
        displayPerformanceMessage();
    }
    
    /**
     * Display a personalized performance message based on grade
     */
    private void displayPerformanceMessage() {
        System.out.println("\nPerformance Analysis:");
        switch (grade) {
            case "A":
                System.out.println("  Excellent performance! Keep up the great work!");
                break;
            case "B":
                System.out.println("  Very good performance! You're doing well!");
                break;
            case "C":
                System.out.println("  Good performance! There's room for improvement.");
                break;
            case "D":
                System.out.println("  Satisfactory performance. More effort needed.");
                break;
            case "Fail":
                System.out.println("  Needs significant improvement. Please seek help.");
                break;
        }
        System.out.println();
    }
    
    // Getter methods
    public String getName() {
        return name;
    }
    
    public double[] getMarks() {
        return marks;
    }
    
    public double getAverage() {
        return average;
    }
    
    public String getGrade() {
        return grade;
    }
}