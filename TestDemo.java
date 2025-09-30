import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Automated test demonstration of the Student Grade Management System
 * This class simulates user input to showcase all features
 */
public class TestDemo {
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("     AUTOMATED DEMO - STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(70));
        System.out.println("\nThis demo will automatically showcase all features of the system.");
        System.out.println("In actual use, you would interact with the menu manually.\n");
        
        // Simulate user input for the demo
        String simulatedInput = 
            "1\n" +           // Add student 1
            "Alice Johnson\n" +
            "95\n" +          // Subject 1
            "88\n" +          // Subject 2
            "92\n" +          // Subject 3
            "1\n" +           // Add student 2
            "Bob Smith\n" +
            "78\n" +
            "82\n" +
            "75\n" +
            "1\n" +           // Add student 3
            "Charlie Brown\n" +
            "65\n" +
            "70\n" +
            "68\n" +
            "1\n" +           // Add student 4
            "Diana Prince\n" +
            "55\n" +
            "58\n" +
            "52\n" +
            "1\n" +           // Add student 5
            "Eve Wilson\n" +
            "42\n" +
            "38\n" +
            "45\n" +
            "2\n" +           // Display all students
            "3\n" +           // Search student
            "Alice\n" +
            "4\n" +           // Display statistics
            "5\n";            // Exit
        
        // Redirect System.in to use simulated input
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream(simulatedInput.getBytes()));
        
        // Run the main program
        StudentGradeManagement.main(new String[]{});
        
        // Restore original System.in
        System.setIn(originalIn);
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("                    DEMO COMPLETED");
        System.out.println("=".repeat(70));
        System.out.println("\nKey Features Demonstrated:");
        System.out.println("  ✓ Adding multiple students with different grades");
        System.out.println("  ✓ Automatic grade calculation (A/B/C/D/Fail)");
        System.out.println("  ✓ Average marks computation");
        System.out.println("  ✓ Displaying all student records");
        System.out.println("  ✓ Searching students by name");
        System.out.println("  ✓ Class statistics and grade distribution");
        System.out.println("  ✓ Input validation and error handling");
        System.out.println("\n");
    }
}