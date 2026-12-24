import java.util.Scanner;

// Parent Class
class Employee {
    protected String employeeName;

    // Requirement 1: Parameterized constructor
    public Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    public void calculateSalary() {
        System.out.println("Calculating salary...");
    }
}

// Child Class 1: FullTimeEmployee
class FullTimeEmployee extends Employee {
    private double basicSalary;
    private double bonus;

    public FullTimeEmployee(String employeeName, double basicSalary, double bonus) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    // Requirements 4 & 5: Override calculateSalary()
    @Override
    public void calculateSalary() {
        double totalSalary = basicSalary + bonus;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

// Child Class 2: PartTimeEmployee
class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String employeeName, int hoursWorked, double hourlyRate) {
        super(employeeName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    // Requirements 4 & 6: Override calculateSalary()
    @Override
    public void calculateSalary() {
        double totalSalary = hoursWorked * hourlyRate;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

// Main Class
public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Reads dynamic inputs if provided, or falls back to Sample Data
        String ftName = sc.hasNext() ? sc.next() : "Arun";
        double basicSalary = sc.hasNextDouble() ? sc.nextDouble() : 30000.0;
        double bonus = sc.hasNextDouble() ? sc.nextDouble() : 5000.0;

        String ptName = sc.hasNext() ? sc.next() : "Priya";
        int hoursWorked = sc.hasNextInt() ? sc.nextInt() : 80;
        double hourlyRate = sc.hasNextDouble() ? sc.nextDouble() : 200.0;

        // Requirement 7: Use Employee references for both child objects
        Employee emp1 = new FullTimeEmployee(ftName, basicSalary, bonus);
        Employee emp2 = new PartTimeEmployee(ptName, hoursWorked, hourlyRate);

        emp1.calculateSalary();
        emp2.calculateSalary();

        sc.close();
    }
}
