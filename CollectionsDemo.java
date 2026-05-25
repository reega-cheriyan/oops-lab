// Question 4: Collections & Employee Sorting
import java.util.*;

// Employee class implementing Comparable for natural ordering (by salary)
class EmployeeRecord implements Comparable<EmployeeRecord> {
    private int id;
    private String name;
    private String designation;
    private double salary;

    // Constructor
    public EmployeeRecord(int id, String name, String designation, double salary) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public double getSalary() {
        return salary;
    }

    // b) Implementing Comparable - natural ordering by salary (ascending)
    @Override
    public int compareTo(EmployeeRecord other) {
        return Double.compare(this.salary, other.salary);
    }

    // Display employee details in formatted manner
    public void display() {
        System.out.printf("| %-4d | %-20s | %-15s | $%,10.2f |%n", id, name, designation, salary);
    }

    @Override
    public String toString() {
        return "EmployeeRecord{id=" + id + ", name='" + name + "', designation='" + designation + "', salary=$" + salary + "}";
    }
}

// b) Comparator to sort employees by salary in descending order
class SalaryDescendingComparator implements Comparator<EmployeeRecord> {
    @Override
    public int compare(EmployeeRecord e1, EmployeeRecord e2) {
        return Double.compare(e2.getSalary(), e1.getSalary()); // Descending order
    }
}

// Comparator to sort employees by name alphabetically
class NameComparator implements Comparator<EmployeeRecord> {
    @Override
    public int compare(EmployeeRecord e1, EmployeeRecord e2) {
        return e1.getName().compareToIgnoreCase(e2.getName());
    }
}

// Main class to demonstrate Collections usage
public class CollectionsDemo {

    // Helper method to print table header
    public static void printTableHeader() {
        System.out.println("+------+----------------------+-----------------+--------------+");
        System.out.printf("| %-4s | %-20s | %-15s | %-12s |%n", "ID", "Name", "Designation", "Salary");
        System.out.println("+------+----------------------+-----------------+--------------+");
    }

    // Helper method to print table footer
    public static void printTableFooter() {
        System.out.println("+------+----------------------+-----------------+--------------+");
    }

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Employee Management System - Q4        ║");
        System.out.println("║   Collections & Employee Sorting         ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // --- a) Store multiple employees in an ArrayList<EmployeeRecord> ---
        System.out.println("--- (a) ArrayList: Storing Multiple Employees ---");
        ArrayList<EmployeeRecord> employeeList = new ArrayList<>();

        // Adding employees to the ArrayList
        employeeList.add(new EmployeeRecord(101, "Alice Johnson", "Manager", 85000.00));
        employeeList.add(new EmployeeRecord(102, "Bob Williams", "Developer", 72000.00));
        employeeList.add(new EmployeeRecord(103, "Carol Davis", "Designer", 65000.00));
        employeeList.add(new EmployeeRecord(104, "David Brown", "Developer", 78000.00));
        employeeList.add(new EmployeeRecord(105, "Eve Wilson", "Tester", 55000.00));
        employeeList.add(new EmployeeRecord(106, "Frank Miller", "Manager", 92000.00));
        employeeList.add(new EmployeeRecord(107, "Grace Lee", "Developer", 70000.00));
        employeeList.add(new EmployeeRecord(108, "Henry Clark", "Intern", 35000.00));

        System.out.println("Employees stored in ArrayList (Original Order):");
        printTableHeader();
        for (EmployeeRecord emp : employeeList) {
            emp.display();
        }
        printTableFooter();
        System.out.println("Total Employees: " + employeeList.size());
        System.out.println();

        // --- b) & c) Sort using Comparable (natural ordering - ascending salary) ---
        System.out.println("--- (b)(c) Sorting by Salary using Comparable (Ascending) ---");
        ArrayList<EmployeeRecord> sortedByComparable = new ArrayList<>(employeeList);
        Collections.sort(sortedByComparable);  // Uses compareTo() from Comparable

        printTableHeader();
        for (EmployeeRecord emp : sortedByComparable) {
            emp.display();
        }
        printTableFooter();
        System.out.println();

        // --- b) & c) Sort using Comparator (descending salary) ---
        System.out.println("--- (b)(c) Sorting by Salary using Comparator (Descending) ---");
        ArrayList<EmployeeRecord> sortedByComparator = new ArrayList<>(employeeList);
        Collections.sort(sortedByComparator, new SalaryDescendingComparator());

        printTableHeader();
        for (EmployeeRecord emp : sortedByComparator) {
            emp.display();
        }
        printTableFooter();
        System.out.println();

        // --- Sorting by Name using Comparator ---
        System.out.println("--- Sorting by Name using Comparator (Alphabetical) ---");
        ArrayList<EmployeeRecord> sortedByName = new ArrayList<>(employeeList);
        Collections.sort(sortedByName, new NameComparator());

        printTableHeader();
        for (EmployeeRecord emp : sortedByName) {
            emp.display();
        }
        printTableFooter();
        System.out.println();

        // --- b) Using Lambda expression as Comparator (Java 8+) ---
        System.out.println("--- Sorting by Salary using Lambda Comparator (Ascending) ---");
        ArrayList<EmployeeRecord> sortedByLambda = new ArrayList<>(employeeList);
        sortedByLambda.sort((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()));

        printTableHeader();
        for (EmployeeRecord emp : sortedByLambda) {
            emp.display();
        }
        printTableFooter();
        System.out.println();

        // --- d) Implement HashMap<Integer, EmployeeRecord> to store employees by ID ---
        System.out.println("--- (d) HashMap: Store Employees Based on Their IDs ---");
        HashMap<Integer, EmployeeRecord> employeeMap = new HashMap<>();

        // Populate HashMap from ArrayList
        for (EmployeeRecord emp : employeeList) {
            employeeMap.put(emp.getId(), emp);
        }

        System.out.println("Employees stored in HashMap<Integer, EmployeeRecord>:");
        System.out.println();

        // Display all entries from HashMap
        printTableHeader();
        for (Map.Entry<Integer, EmployeeRecord> entry : employeeMap.entrySet()) {
            entry.getValue().display();
        }
        printTableFooter();
        System.out.println();

        // Demonstrate HashMap operations
        System.out.println("--- HashMap Operations ---");

        // Search by ID
        int searchId = 104;
        System.out.println("Searching for Employee with ID " + searchId + ":");
        if (employeeMap.containsKey(searchId)) {
            EmployeeRecord found = employeeMap.get(searchId);
            System.out.println("  Found: " + found.getName() + " | " + found.getDesignation() + " | $" + found.getSalary());
        } else {
            System.out.println("  Employee not found.");
        }
        System.out.println();

        // Search for non-existent ID
        int searchId2 = 999;
        System.out.println("Searching for Employee with ID " + searchId2 + ":");
        if (employeeMap.containsKey(searchId2)) {
            EmployeeRecord found = employeeMap.get(searchId2);
            System.out.println("  Found: " + found.getName());
        } else {
            System.out.println("  Employee not found.");
        }
        System.out.println();

        // Display all keys (IDs)
        System.out.println("All Employee IDs in HashMap: " + employeeMap.keySet());
        System.out.println("Total entries in HashMap: " + employeeMap.size());

        System.out.println();
        System.out.println("=== Program Completed Successfully ===");
    }
}