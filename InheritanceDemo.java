// Question 2: Inheritance & Polymorphism

// a) Base class Employee with attributes (name, ID, salary)
class EmployeeBase {
    protected String name;
    protected String id;
    protected double salary;

    // Constructor
    public EmployeeBase(String name, String id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    // Method to display role - will be overridden by subclasses
    public void showRole() {
        System.out.println("Role: General Employee");
    }

    // Method to display employee details
    public void displayInfo() {
        System.out.println("Name   : " + name);
        System.out.println("ID     : " + id);
        System.out.println("Salary : $" + salary);
    }
}

// b) Derived subclass Manager that overrides showRole()
class Manager extends EmployeeBase {
    private String department;

    // Constructor using super keyword to call parent constructor
    public Manager(String name, String id, double salary, String department) {
        super(name, id, salary);  // c) Using super to access parent constructor
        this.department = department;
    }

    // Overriding showRole() method
    @Override
    public void showRole() {
        super.showRole();  // c) Using super to access parent class method
        System.out.println("Role (Overridden): Manager");
        System.out.println("Department: " + department);
    }

    // Manager-specific method
    public void conductMeeting() {
        System.out.println(name + " is conducting a team meeting.");
    }
}

// b) Derived subclass Developer that overrides showRole()
class Developer extends EmployeeBase {
    private String programmingLanguage;

    // Constructor using super keyword to call parent constructor
    public Developer(String name, String id, double salary, String programmingLanguage) {
        super(name, id, salary);  // c) Using super to access parent constructor
        this.programmingLanguage = programmingLanguage;
    }

    // Overriding showRole() method
    @Override
    public void showRole() {
        super.showRole();  // c) Using super to access parent class method
        System.out.println("Role (Overridden): Developer");
        System.out.println("Programming Language: " + programmingLanguage);
    }

    // Developer-specific method
    public void writeCode() {
        System.out.println(name + " is writing code in " + programmingLanguage + ".");
    }
}

// Main class to demonstrate inheritance and polymorphism
public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   Employee Management System - Q2        ║");
        System.out.println("║   Inheritance & Polymorphism             ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();

        // --- a) Creating base class object ---
        System.out.println("--- (a) Base Class: EmployeeBase ---");
        EmployeeBase emp = new EmployeeBase("John Smith", "EMP001", 50000);
        emp.displayInfo();
        emp.showRole();
        System.out.println();

        // --- b) Creating subclass objects ---
        System.out.println("--- (b) Subclass: Manager ---");
        Manager manager = new Manager("Alice Johnson", "MGR001", 85000, "Engineering");
        manager.displayInfo();
        manager.showRole();
        manager.conductMeeting();
        System.out.println();

        System.out.println("--- (b) Subclass: Developer ---");
        Developer developer = new Developer("Bob Williams", "DEV001", 72000, "Java");
        developer.displayInfo();
        developer.showRole();
        developer.writeCode();
        System.out.println();

        // --- c) Demonstrating super keyword usage ---
        System.out.println("--- (c) super Keyword ---");
        System.out.println("Note: In the output above, 'Role: General Employee' appears");
        System.out.println("before the overridden role because super.showRole() is called");
        System.out.println("inside the subclass methods to access the parent class method.");
        System.out.println();

        // --- d) Runtime Polymorphism (Dynamic Method Dispatch) ---
        System.out.println("--- (d) Runtime Polymorphism ---");
        System.out.println("Using EmployeeBase reference to call showRole() on different objects:");
        System.out.println();

        // Parent reference holding child objects
        EmployeeBase empRef1 = new Manager("Carol Davis", "MGR002", 90000, "Marketing");
        EmployeeBase empRef2 = new Developer("David Brown", "DEV002", 75000, "Python");

        System.out.println("[EmployeeBase reference -> Manager object]");
        empRef1.displayInfo();
        empRef1.showRole();  // Calls Manager's showRole() at runtime
        System.out.println();

        System.out.println("[EmployeeBase reference -> Developer object]");
        empRef2.displayInfo();
        empRef2.showRole();  // Calls Developer's showRole() at runtime
        System.out.println();

        // Demonstrating polymorphism with an array
        System.out.println("--- Polymorphism with Array ---");
        EmployeeBase[] employees = new EmployeeBase[3];
        employees[0] = new EmployeeBase("Eve Wilson", "EMP002", 45000);
        employees[1] = new Manager("Frank Miller", "MGR003", 95000, "Finance");
        employees[2] = new Developer("Grace Lee", "DEV003", 78000, "JavaScript");

        System.out.println("Iterating through EmployeeBase array and calling showRole():");
        System.out.println();
        for (int i = 0; i < employees.length; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            employees[i].displayInfo();
            employees[i].showRole();  // JVM decides which method to call at runtime
            System.out.println("----------------------------------");
        }

        System.out.println();
        System.out.println("=== Program Completed Successfully ===");
    }
}