// Question 3: Exception Handling in Performance Ratings
import java.util.Scanner;

// b) Custom Exception class for invalid ratings
class InvalidRatingException extends Exception {
    private int invalidRating;

    public InvalidRatingException(int rating) {
        super("Invalid Rating: " + rating + ". Rating must be between 1 and 5.");
        this.invalidRating = rating;
    }

    public int getInvalidRating() {
        return invalidRating;
    }
}

// a) PerformanceRating class that assigns ratings (1-5) to employees
class PerformanceRating {
    private String employeeName;
    private String employeeId;
    private int rating;

    // Constructor
    public PerformanceRating(String employeeName, String employeeId) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.rating = 0; // Not yet rated
    }

    // d) Method uses 'throws' in declaration to indicate it may throw InvalidRatingException
    public void assignRating(int rating) throws InvalidRatingException {
        // b) Throw custom exception if rating is invalid (<1 or >5)
        if (rating < 1 || rating > 5) {
            throw new InvalidRatingException(rating);
        }
        this.rating = rating;
        System.out.println("Rating " + rating + " assigned successfully to " + employeeName + ".");
    }

    // Method to get rating description
    public String getRatingDescription() {
        switch (rating) {
            case 1: return "Poor";
            case 2: return "Below Average";
            case 3: return "Average";
            case 4: return "Good";
            case 5: return "Excellent";
            default: return "Not Rated";
        }
    }

    // Display performance details
    public void displayPerformance() {
        System.out.println("Employee Name : " + employeeName);
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Rating        : " + (rating > 0 ? rating + "/5" : "Not Rated"));
        System.out.println("Description   : " + getRatingDescription());
    }

    // Getters
    public String getEmployeeName() {
        return employeeName;
    }

    public int getRating() {
        return rating;
    }
}

// Main class to demonstrate exception handling
public class ExceptionHandlingDemo {

    // d) Method with throws declaration - validates and processes rating
    public static void processRating(PerformanceRating pr, int rating) throws InvalidRatingException {
        System.out.println("Processing rating: " + rating + " for " + pr.getEmployeeName());
        pr.assignRating(rating);
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Employee Management System - Q3        ║");
        System.out.println("║   Exception Handling in Performance      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // Create PerformanceRating objects for employees
        PerformanceRating emp1 = new PerformanceRating("Alice Johnson", "EMP001");
        PerformanceRating emp2 = new PerformanceRating("Bob Williams", "EMP002");
        PerformanceRating emp3 = new PerformanceRating("Carol Davis", "EMP003");

        // --- Test Case 1: Valid Rating ---
        System.out.println("--- Test Case 1: Valid Rating (4) ---");
        // c) Using try-catch-finally to handle exception gracefully
        try {
            processRating(emp1, 4);
            emp1.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp1.getEmployeeName());
        }
        System.out.println();

        // --- Test Case 2: Invalid Rating (too high) ---
        System.out.println("--- Test Case 2: Invalid Rating (7 - too high) ---");
        // c) Using try-catch-finally to handle exception gracefully
        try {
            processRating(emp2, 7);  // This will throw InvalidRatingException
            emp2.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid rating value was: " + e.getInvalidRating());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp2.getEmployeeName());
        }
        System.out.println();

        // --- Test Case 3: Invalid Rating (negative) ---
        System.out.println("--- Test Case 3: Invalid Rating (-1 - negative) ---");
        // c) Using try-catch-finally to handle exception gracefully
        try {
            processRating(emp3, -1);  // This will throw InvalidRatingException
            emp3.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid rating value was: " + e.getInvalidRating());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp3.getEmployeeName());
        }
        System.out.println();

        // --- Test Case 4: Valid Rating (boundary value) ---
        System.out.println("--- Test Case 4: Valid Rating (1 - boundary) ---");
        try {
            processRating(emp2, 1);
            emp2.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp2.getEmployeeName());
        }
        System.out.println();

        // --- Test Case 5: Valid Rating (boundary value) ---
        System.out.println("--- Test Case 5: Valid Rating (5 - boundary) ---");
        try {
            processRating(emp3, 5);
            emp3.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp3.getEmployeeName());
        }
        System.out.println();

        // --- Test Case 6: Invalid Rating (zero) ---
        System.out.println("--- Test Case 6: Invalid Rating (0 - zero) ---");
        PerformanceRating emp4 = new PerformanceRating("David Brown", "EMP004");
        try {
            processRating(emp4, 0);
            emp4.displayPerformance();
        } catch (InvalidRatingException e) {
            System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            System.out.println("Invalid rating value was: " + e.getInvalidRating());
        } finally {
            System.out.println("[Finally Block] Rating process completed for " + emp4.getEmployeeName());
        }
        System.out.println();

        // --- Interactive Demo with Scanner ---
        System.out.println("--- Interactive Demo ---");
        Scanner scanner = new Scanner(System.in);
        PerformanceRating empInteractive = new PerformanceRating("Test Employee", "EMP999");

        System.out.print("Enter a rating (1-5) for Test Employee: ");
        try {
            int userRating = Integer.parseInt(scanner.nextLine().trim());
            try {
                processRating(empInteractive, userRating);
                System.out.println();
                empInteractive.displayPerformance();
            } catch (InvalidRatingException e) {
                System.out.println("EXCEPTION CAUGHT: " + e.getMessage());
            } finally {
                System.out.println("[Finally Block] Interactive rating process completed.");
            }
        } catch (NumberFormatException e) {
            System.out.println("EXCEPTION CAUGHT: Invalid input. Please enter a numeric value.");
        }

        System.out.println();
        System.out.println("=== Program Completed Successfully ===");
        scanner.close();
    }
}