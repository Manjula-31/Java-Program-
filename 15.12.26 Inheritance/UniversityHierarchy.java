
class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;

        System.out.println("Institution Object Created");
    }

    void cleanup() {
        System.out.println("Institution Object Cleaned Up");
    }
}

class College extends Institution {
    String affiliatedUniversity;
    int numberOfDepartments;

    College(String name, String location,
            String affiliatedUniversity, int numberOfDepartments) {

        super(name, location);

        this.affiliatedUniversity = affiliatedUniversity;
        this.numberOfDepartments = numberOfDepartments;

        System.out.println("College Object Created");
    }

    void cleanup() {
        System.out.println("College Object Cleaned Up");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String affiliatedUniversity, int numberOfDepartments,
               String deptName, String hod) {

        super(name, location, affiliatedUniversity, numberOfDepartments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Object Created");
    }

    void display() {
        System.out.println("\n--- Department Details ---");
        System.out.println("Institution: " + name);
        System.out.println("Location: " + location);
        System.out.println("University: " + affiliatedUniversity);
        System.out.println("Departments: " + numberOfDepartments);
        System.out.println("Department Name: " + deptName);
        System.out.println("HOD: " + hod);
    }

    void cleanup() {
        System.out.println("Department Object Cleaned Up");
        super.cleanup();
    }
}

public class UniversityHierarchy {
    public static void main(String[] args) {

        Department d1 = new Department(
            "Hindusthan College",
            "Coimbatore",
            "Anna University",
            8,
            "Computer Science",
            "Dr. Kumar"
        );

        d1.display();

        System.out.println("\n--- Cleanup Process ---");

        d1.cleanup();

        d1 = null;

        System.out.println("\nObject reference removed.");
    }
}


