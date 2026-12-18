
class Employee {
    int id;
    String name;

    Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    protected double calculateSalary() {
        return 0;
    }
}

class PermanentEmployee extends Employee {
    double basic;

    PermanentEmployee(int id, String name, double basic) {
        super(id, name);
        this.basic = basic;
    }

    @Override
    protected double calculateSalary() {
        return basic + (basic * 0.20) + (basic * 0.10);
    }
}

class ContractEmployee extends Employee {
    int days;
    double wage;

    ContractEmployee(int id, String name, int days, double wage) {
        super(id, name);
        this.days = days;
        this.wage = wage;
    }

    @Override
    public double calculateSalary() {
        return days * wage;
    }
}

class Intern extends Employee {
    Intern(int id, String name) {
        super(id, name);
    }

    @Override
    protected double calculateSalary() {
        return 12000;
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(101, "Arun", 30000);
        Employee e2 = new ContractEmployee(102, "Bala", 20, 800);
        Employee e3 = new Intern(103, "Priya");

        System.out.println("Permanent Salary: " + e1.calculateSalary());
        System.out.println("Contract Salary: " + e2.calculateSalary());
        System.out.println("Intern Salary: " + e3.calculateSalary());
    }
}
