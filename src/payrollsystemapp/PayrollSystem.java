/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//package payrollsystemapp;
import java.util.*;

// Interface
interface Payable {
    double calculateNetSalary();
    void generatePayslip();
}

// Abstract class
abstract class Employee {
    private String empId;
    private String name;
    private double basicSalary;

    public Employee(String empId, String name, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    public String getEmpId() { return empId; }
    public String getName() { return name; }
    public double getBasicSalary() { return basicSalary; }

    public void setName(String name) { this.name = name; }
    public void setBasicSalary(double basicSalary) { this.basicSalary = basicSalary; }

    public abstract double calculateTax();
}

// PermanentEmployee Class
class PermanentEmployee extends Employee implements Payable {
    private double bonus;

    public PermanentEmployee(String empId, String name, double basicSalary, double bonus) {
        super(empId, name, basicSalary);
        this.bonus = bonus;
    }

    public double getBonus() { return bonus; }

    @Override
    public double calculateTax() {
        return 0.10 * (getBasicSalary() + bonus);
    }

    @Override
    public double calculateNetSalary() {
        return (getBasicSalary() + bonus) - calculateTax();
    }

    @Override
    public void generatePayslip() {
        System.out.println("\n---- Payslip ----");
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Name: " + getName());
        System.out.println("Type: Permanent");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Bonus: " + bonus);
        System.out.println("Tax: " + calculateTax());
        System.out.println("Net Salary: " + calculateNetSalary());
        System.out.println("-----------------\n");
    }
}

// ContractEmployee Class (matches assignment wording)
class ContractEmployee extends Employee implements Payable {
    private int contractDuration; // in months

    public ContractEmployee(String empId, String name, double basicSalary, int contractDuration) {
        super(empId, name, basicSalary);
        this.contractDuration = contractDuration;
    }

    public int getContractDuration() { return contractDuration; }

    @Override
    public double calculateTax() {
        return 0.05 * getBasicSalary();
    }

    @Override
    public double calculateNetSalary() {
        return getBasicSalary() - calculateTax();
    }

    @Override
    public void generatePayslip() {
        System.out.println("\n---- Payslip ----");
        System.out.println("Employee ID: " + getEmpId());
        System.out.println("Name: " + getName());
        System.out.println("Type: Contract");
        System.out.println("Basic Salary: " + getBasicSalary());
        System.out.println("Contract Duration: " + contractDuration + " months");
        System.out.println("Tax: " + calculateTax());
        System.out.println("Net Salary: " + calculateNetSalary());
        System.out.println("-----------------\n");
    }
}

// Main Class - Payroll System
public class PayrollSystem {
    private static final int MAX_EMPLOYEES = 5;
    private static ArrayList<Employee> employees = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;

        System.out.println("---Welcome to Employee Payroll Management System---");
        

        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Highest Net Salary");
            System.out.println("5. Average Salary");
            System.out.println("6. Generate Payslip");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number (1–7).");
                sc.nextLine(); // clear invalid input
                continue;
            }

            switch (choice) {
                case 1:
                    addEmployee(sc);
                    break;
                case 2:
                    viewAllEmployees();
                    break;
                case 3:
                    searchEmployee(sc);
                    break;
                case 4:
                    showHighestNetSalary();
                    break;
                case 5:
                    showAverageSalary();
                    break;
                case 6:
                    generatePayslip(sc);
                    break;
                case 7:
                    exitSummary();
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 7);

        sc.close();
    }

    private static void addEmployee(Scanner sc) {
        if (employees.size() >= MAX_EMPLOYEES) {
            System.out.println("Cannot add more employees (max " + MAX_EMPLOYEES + ").");
            return;
        }

        System.out.print("Enter Employee Type (Permanent/Contract): ");
        String type = sc.nextLine().trim();

        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        for (Employee emp : employees) {
            if (emp.getEmpId().equalsIgnoreCase(id)) {
                System.out.println("Error: Employee ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        double basicSalary;
        try {
            basicSalary = sc.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter a valid salary.");
            sc.nextLine();
            return;
        }

        sc.nextLine();

        if (basicSalary <= 0) {
            System.out.println("Error: Salary must be positive.");
            return;
        }

        if (type.equalsIgnoreCase("Permanent")) {
            System.out.print("Enter Bonus: ");
            double bonus;
            try {
                bonus = sc.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid bonus.");
                sc.nextLine();
                return;
            }
            if (bonus < 0) {
                System.out.println("Error: Bonus must be positive.");
                return;
            }
            employees.add(new PermanentEmployee(id, name, basicSalary, bonus));
        } else if (type.equalsIgnoreCase("Contract")) {
            System.out.print("Enter Contract Duration (in months): ");
            int duration;
            try {
                duration = sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Please enter a valid duration.");
                sc.nextLine();
                return;
            }
            if (duration <= 0) {
                System.out.println("Error: Duration must be positive.");
                return;
            }
            employees.add(new ContractEmployee(id, name, basicSalary, duration));
        } else {
            System.out.println("Invalid employee type.");
            return;
        }

        System.out.println("Employee added successfully!");
    }

    private static void viewAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employees to display.");
            return;
        }

        System.out.println("\n---------------------------------------------------------------");
        System.out.printf("%-8s %-15s %-10s %-12s %-15s %-10s %-10s\n",
                "ID", "Name", "Type", "BasicSalary", "Bonus/Duration", "Tax", "NetSalary");
        System.out.println("---------------------------------------------------------------");

        for (Employee emp : employees) {
            String type;
            double tax;
            double net;
            String bonusOrDur;

            if (emp instanceof PermanentEmployee pe) {
                type = "Permanent";
                bonusOrDur = String.valueOf(pe.getBonus());
            } else {
                ContractEmployee ce = (ContractEmployee) emp;
                type = "Contract";
                bonusOrDur = ce.getContractDuration() + " months";
            }

            tax = emp.calculateTax();
            net = ((Payable) emp).calculateNetSalary();

            System.out.printf("%-8s %-15s %-10s %-12.2f %-15s %-10.2f %-10.2f\n",
                    emp.getEmpId(), emp.getName(), type, emp.getBasicSalary(), bonusOrDur, tax, net);
        }
        System.out.println("---------------------------------------------------------------");
    }

    private static void searchEmployee(Scanner sc) {
        System.out.print("Enter Employee ID to search: ");
        String id = sc.nextLine();

        for (Employee emp : employees) {
            if (emp.getEmpId().equalsIgnoreCase(id)) {
                ((Payable) emp).generatePayslip();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    private static void showHighestNetSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        Employee highest = employees.get(0);
        double maxNet = ((Payable) highest).calculateNetSalary();

        for (Employee emp : employees) {
            double net = ((Payable) emp).calculateNetSalary();
            if (net > maxNet) {
                maxNet = net;
                highest = emp;
            }
        }

        System.out.println("\nEmployee with Highest Net Salary:");
        ((Payable) highest).generatePayslip();
    }

    private static void showAverageSalary() {
        if (employees.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        double total = 0;
        for (Employee emp : employees) {
            total += ((Payable) emp).calculateNetSalary();
        }

        double avg = total / employees.size();
        System.out.printf("Average Net Salary: %.2f\n", avg);
    }

    private static void generatePayslip(Scanner sc) {
        System.out.print("Enter Employee ID: ");
        String id = sc.nextLine();

        for (Employee emp : employees) {
            if (emp.getEmpId().equalsIgnoreCase(id)) {
                ((Payable) emp).generatePayslip();
                return;
            }
        }
        System.out.println("Employee not found!");
    }

    private static void exitSummary() {
        System.out.println("\nExiting Payroll System...");
        System.out.println("Total Employees: " + employees.size());
        showAverageSalary();
        System.out.println("Goodbye!");
    }
}