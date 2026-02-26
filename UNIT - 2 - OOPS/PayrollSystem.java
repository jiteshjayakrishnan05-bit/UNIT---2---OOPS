import java.util.Scanner;

interface SalaryCalculation {
    void calculateSalary();
    void displayDetails();
}


class Employee implements SalaryCalculation {

    
    private String empName;
    private int empId;
    private double basicSalary;
    private double hra;
    private double da;
    private double netSalary;

    
    public Employee(String empName, int empId, double basicSalary, double hra, double da) {
        this.empName = empName;
        this.empId = empId;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    
    public void calculateSalary() {
        netSalary = basicSalary + hra + da;
    }

    
    public void displayDetails() {
        System.out.println("\n------ Employee Payroll Details ------");
        System.out.println("Employee Name : " + empName);
        System.out.println("Employee ID   : " + empId);
        System.out.println("Basic Salary  : " + basicSalary);
        System.out.println("HRA           : " + hra);
        System.out.println("DA            : " + da);
        System.out.println("Net Salary    : " + netSalary);
    }
}


public class PayrollSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        System.out.print("Enter HRA: ");
        double hra = sc.nextDouble();

        System.out.print("Enter DA: ");
        double da = sc.nextDouble();

        
        Employee emp = new Employee(name, id, basic, hra, da);

        emp.calculateSalary();
        emp.displayDetails();

        sc.close();
    }
}
