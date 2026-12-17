
class Vehicle {

    String registrationNumber;
    String vehicleType;

    static int totalVehicles = 0;

    Vehicle(String registrationNumber, String vehicleType) {
        this.registrationNumber = registrationNumber;
        this.vehicleType = vehicleType;
        totalVehicles++;
    }

    void display() {
        System.out.println("Registration: " + registrationNumber);
        System.out.println("Vehicle Type: " + vehicleType);
    }

    static boolean compareCategory(Vehicle v1, Vehicle v2) {
        return v1.vehicleType.equalsIgnoreCase(v2.vehicleType);
    }

    static void displayTotal() {
        System.out.println("Total Vehicles: " + totalVehicles);
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN01AB1234", "Car");
        Vehicle v2 = new Vehicle("TN02CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN03EF9012", "Car");
        Vehicle v4 = new Vehicle("TN04GH3456", "Bus");

        v1.display();
        v2.display();
        v3.display();
        v4.display();

        Vehicle.displayTotal();

        System.out.println("V1 and V3 same category: " +
                Vehicle.compareCategory(v1, v3));

        System.out.println("V1 and V2 same category: " +
                Vehicle.compareCategory(v1, v2));
    }
}
