
abstract class Employee {
    final int employeeId;
    String name;

    Employee(int id, String name) {
        employeeId = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    double basicSalary;

    TeachingStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    double calculateSalary() {
        return basicSalary + basicSalary * 0.20;
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary;

    AdministrativeStaff(int id, String name, double salary) {
        super(id, name);
        basicSalary = salary;
    }

    @Override
    double calculateSalary() {
        return basicSalary + basicSalary * 0.10;
    }
}

public class UniversityEmployee {
    public static void main(String[] args) {

        Employee e;

        e = new TeachingStaff(101, "Arun", 30000);
        e.displayDetails();

        System.out.println();

        e = new AdministrativeStaff(102, "Priya", 25000);
        e.displayDetails();
    }
}
