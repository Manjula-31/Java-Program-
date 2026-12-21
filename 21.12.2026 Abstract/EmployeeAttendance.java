
abstract class Employee {
    String name;
    final String attendancePolicyCode;
    int presentDays;
    int totalDays;
    double dailySalary;

    Employee(String name, String code, int present,
             int total, double salary) {
        this.name = name;
        attendancePolicyCode = code;
        presentDays = present;
        totalDays = total;
        dailySalary = salary;
    }

    void recordAttendance() {
        System.out.println("Attendance recorded for " + name);
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Employee: " + name);
        System.out.println("Policy Code: " + attendancePolicyCode);
        System.out.println("Present Days: " + presentDays);
        System.out.println("Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {

    PermanentEmployee(String name, String code, int present,
                      int total, double salary) {
        super(name, code, present, total, salary);
    }

    @Override
    double calculateDeduction() {
        int absentDays = totalDays - presentDays;
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {

    ContractEmployee(String name, String code, int present,
                     int total, double salary) {
        super(name, code, present, total, salary);
    }

    @Override
    double calculateDeduction() {
        int absentDays = totalDays - presentDays;
        return absentDays * dailySalary * 1.5;
    }
}

public class EmployeeAttendance {
    public static void main(String[] args) {

        Employee e;

        e = new PermanentEmployee("Arun", "POL101", 25, 30, 1000);
        e.recordAttendance();
        e.generateReport();

        System.out.println();

        e = new ContractEmployee("Priya", "POL102", 25, 30, 800);
        e.recordAttendance();
        e.generateReport();
    }
}
