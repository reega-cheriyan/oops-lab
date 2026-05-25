import java.util.Scanner;

public class Employee {
    // Instance variables
    private String name;
    private String id;
    private String designation;

    // Constructor
    public Employee(String name, String id, String designation) {
        this.name = name;
        this.id = id;
        this.designation = designation;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getDesignation() {
        return designation;
    }

    // a) Display employee details
    public void displayDetails() {
        System.out.println("========== Employee Details ==========");
        System.out.println("Name        : " + name);
        System.out.println("ID          : " + id);
        System.out.println("Designation : " + designation);
        System.out.println("======================================");
    }

    // b) Convert name to uppercase and display
    public String getNameInUpperCase() {
        return name.toUpperCase();
    }

    public void displayNameInUpperCase() {
        System.out.println("Name in Uppercase: " + getNameInUpperCase());
    }

    // c) Compare two employee names to check if they are identical
    public static boolean compareNames(Employee emp1, Employee emp2) {
        return emp1.getName().equalsIgnoreCase(emp2.getName());
    }

    // d) Extract and display initials using char array
    public String getInitials() {
        String[] parts = name.trim().split("\\s+");
        char[] initials = new char[parts.length];
        for (int i = 0; i < parts.length; i++) {
            initials[i] = parts[i].charAt(0);
        }
        return new String(initials);
    }

    public void displayInitials() {
        String[] parts = name.trim().split("\\s+");
        char[] initials = new char[parts.length];
        for (int i = 0; i < parts.length; i++) {
            initials[i] = parts[i].charAt(0);
        }
        System.out.print("Initials: ");
        for (char c : initials) {
            System.out.print(Character.toUpperCase(c) + ". ");
        }
        System.out.println();
    }

    // e) Append department code to employee name using StringBuilder
    public String appendDepartmentCode(String departmentCode) {
        StringBuilder sb = new StringBuilder(name);
        sb.append(" [").append(departmentCode).append("]");
        return sb.toString();
    }

    public void displayNameWithDepartment(String departmentCode) {
        StringBuilder sb = new StringBuilder(name);
        sb.append(" [").append(departmentCode).append("]");
        System.out.println("Name with Department Code: " + sb.toString());
    }

    // Main method to demonstrate all operations
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Employee Management System - Q1        ║");
        System.out.println("║   String Operations & Manipulations      ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // --- a) Accept and store employee details using String ---
        System.out.println("--- (a) Accept and Store Employee Details ---");
        System.out.print("Enter Employee 1 Name: ");
        String name1 = scanner.nextLine();
        System.out.print("Enter Employee 1 ID: ");
        String id1 = scanner.nextLine();
        System.out.print("Enter Employee 1 Designation: ");
        String desig1 = scanner.nextLine();

        Employee emp1 = new Employee(name1, id1, desig1);

        System.out.println();
        System.out.print("Enter Employee 2 Name: ");
        String name2 = scanner.nextLine();
        System.out.print("Enter Employee 2 ID: ");
        String id2 = scanner.nextLine();
        System.out.print("Enter Employee 2 Designation: ");
        String desig2 = scanner.nextLine();

        Employee emp2 = new Employee(name2, id2, desig2);

        System.out.println();
        System.out.println("--- Employee 1 ---");
        emp1.displayDetails();
        System.out.println();
        System.out.println("--- Employee 2 ---");
        emp2.displayDetails();

        // --- b) Convert name to uppercase ---
        System.out.println();
        System.out.println("--- (b) Name in Uppercase ---");
        emp1.displayNameInUpperCase();
        emp2.displayNameInUpperCase();

        // --- c) Compare two employee names ---
        System.out.println();
        System.out.println("--- (c) Compare Employee Names ---");
        if (compareNames(emp1, emp2)) {
            System.out.println("Result: Both employee names are IDENTICAL.");
        } else {
            System.out.println("Result: Employee names are DIFFERENT.");
        }

        // --- d) Extract and display initials using char array ---
        System.out.println();
        System.out.println("--- (d) Extract Initials Using Char Array ---");
        System.out.print("Employee 1 - ");
        emp1.displayInitials();
        System.out.print("Employee 2 - ");
        emp2.displayInitials();

        // --- e) Append department code using StringBuilder ---
        System.out.println();
        System.out.println("--- (e) Append Department Code (StringBuilder) ---");
        System.out.print("Enter Department Code for Employee 1: ");
        String deptCode1 = scanner.nextLine();
        System.out.print("Enter Department Code for Employee 2: ");
        String deptCode2 = scanner.nextLine();

        emp1.displayNameWithDepartment(deptCode1);
        emp2.displayNameWithDepartment(deptCode2);

        System.out.println();
        System.out.println("=== Program Completed Successfully ===");

        scanner.close();
    }
}