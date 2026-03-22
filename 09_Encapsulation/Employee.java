import java.util.*;
abstract class Employee {
    private int employeeId;
    private String name;
    private double baseSalary;

    public Employee(int employeeId, String name, double baseSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getBaseSalary() { return baseSalary; }
    public void setBaseSalary(double baseSalary) { this.baseSalary = baseSalary; }

    public abstract double calculateSalary();
    public void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Calculated Salary: " + calculateSalary());
    }
}
interface Department {
    void assignDepartment(String deptName);
    void getDepartmentDetails();
}
class FullTimeEmployee extends Employee implements Department {
    private String department;
    public FullTimeEmployee(int employeeId, String name, double baseSalary) {
        super(employeeId, name, baseSalary);
    }
    @Override
    public double calculateSalary() {
        return getBaseSalary();
    }
    @Override
    public void assignDepartment(String deptName) {
        this.department = deptName;
    }
    @Override
    public void getDepartmentDetails() {
        System.out.println("Department: " + department);
    }
}
class PartTimeEmployee extends Employee implements Department {
    private int hoursWorked;
    private double hourlyRate;
    private String department;
    public PartTimeEmployee(int employeeId, String name, double hourlyRate, int hoursWorked) {
        super(employeeId, name, 0); // baseSalary not used directly
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }
    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
    @Override
    public void assignDepartment(String deptName) {
        this.department = deptName;
    }
    @Override
    public void getDepartmentDetails() {
        System.out.println("Department: " + department);
    }
}
public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine(); 
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1));
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Is this employee Full-time (F) or Part-time (P)? ");
            char type = sc.next().charAt(0);

            if (type == 'F' || type == 'f') {
                System.out.print("Enter Base Salary: ");
                double baseSalary = sc.nextDouble();
                sc.nextLine();
                FullTimeEmployee fte = new FullTimeEmployee(id, name, baseSalary);
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                fte.assignDepartment(dept);
                employees.add(fte);
            } else {
                System.out.print("Enter Hourly Rate: ");
                double rate = sc.nextDouble();
                System.out.print("Enter Hours Worked: ");
                int hours = sc.nextInt();
                sc.nextLine();
                PartTimeEmployee pte = new PartTimeEmployee(id, name, rate, hours);
                System.out.print("Enter Department: ");
                String dept = sc.nextLine();
                pte.assignDepartment(dept);
                employees.add(pte);
            }
        }
        System.out.println("\n--- Employee Details ---");
        for (Employee emp : employees) {
            emp.displayDetails();
            if (emp instanceof Department) {
                ((Department) emp).getDepartmentDetails();
            }
        }
    }
}