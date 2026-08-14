abstract class Employee {

    int employeeId;
    String employeeName;
    double basicSalary;

    Employee(int employeeId, String employeeName, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Final Salary: " + calculateSalary());
    }
}

class Developer extends Employee {

    double bonus = 5000;

    Developer(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

class Tester extends Employee {

    double testingAllowance = 3000;

    Tester(int id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + testingAllowance;
    }
}

public class q2 {
    public static void main(String[] args) {

        Employee developer = new Developer(101, "Arun", 40000);
        Employee tester = new Tester(102, "Kumar", 35000);

        developer.displayDetails();
        System.out.println();

        tester.displayDetails();
    }
}