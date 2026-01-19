import java.util.Scanner;

public class StudentResultSystem {

    // Keep the scanner static so we don't have to reopen it in every method
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        
        System.out.println("==========================================");
        System.out.println("   STUDENT RESULT PROCESSING SYSTEM v1.0  ");
        System.out.println("==========================================");

        boolean isSystemRunning = true;

        // Main application loop
        while (isSystemRunning) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Add Student Result");
            System.out.println("2. Exit Application");
            System.out.print("Select an option (1-2): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    processStudent();
                    break;
                
                case "2":
                    System.out.println("Exiting system... Goodbye!");
                    isSystemRunning = false; // This breaks the while loop naturally
                    break;

                default:
                    // 5. Using 'continue' to restart the loop immediately
                    System.out.println("Invalid choice! Please type '1' or '2'.");
                    continue; 
            }
        }
        
        scanner.close();
    }

    // 7. Refactored logic: This method handles the entire student entry process
    public static void processStudent() {
        System.out.print("\nEnter Student Name: ");
        String name = scanner.nextLine();

        // Simple validation to make sure they actually typed a name
        if (name.length() == 0) {
            System.out.println("Error: Name cannot be empty.");
            return; 
        }

        // 3. Validation Logic: separate method to keep this clean
        double marks = getValidMarks();

        // If marks are -1, it means the user cancelled or failed input
        if (marks == -1) {
            return;
        }

        // Calculate grade and show the final card
        char grade = calculateGrade(marks);
        displayResult(name, marks, grade);
    }

    // Helper method to ensure we only get numbers between 0-100
    public static double getValidMarks() {
        while (true) {
            System.out.print("Enter Marks (0-100): ");
            String input = scanner.nextLine();

            // Check if user accidentally typed text instead of numbers
            try {
                double marks = Double.parseDouble(input);

                // 3. Range validation
                if (marks < 0 || marks > 100) {
                    System.out.println(">> Error: Marks must be between 0 and 100. Try again.");
                    continue; // 5. Skip the rest and ask again
                }
                
                return marks;

            } catch (NumberFormatException e) {
                System.out.println(">> Error: That's not a number. Please enter digits (e.g., 85).");
            }
        }
    }

    // 2. Logic to assign grades using both Switch and If-Else
    public static char calculateGrade(double marks) {
        // We divide by 10 to check ranges in a switch (e.g., 85 becomes 8)
        int range = (int) marks / 10;

        switch (range) {
            case 10: 
            case 9:
                return 'A'; // 90-100
            case 8:
                return 'B'; // 80-89
            case 7:
                return 'C'; // 70-79
            case 6:
                return 'D'; // 60-69
            default:
                // Using if-else for the lower ranges as requested
                if (marks >= 50) {
                    return 'E';
                } else {
                    return 'F';
                }
        }
    }

    // 6. Display final summary
    public static void displayResult(String name, double marks, char grade) {
        // A little calculation for percentage (same as marks if total is 100)
        double percentage = marks; 

        System.out.println("\n********************************");
        System.out.println("       OFFICIAL REPORT CARD       ");
        System.out.println("********************************");
        System.out.println(" Name        : " + name.toUpperCase());
        System.out.println(" Marks       : " + marks);
        System.out.println(" Percentage  : " + percentage + "%");
        System.out.println(" Final Grade : " + grade);
        
        // Quick pass/fail check
        if (grade == 'F') {
            System.out.println(" Result      : FAILED");
        } else {
            System.out.println(" Result      : PASSED");
        }
        System.out.println("********************************\n");
    }
}