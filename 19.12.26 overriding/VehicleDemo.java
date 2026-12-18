
class Vehicle {

    protected void startEngine() {
        System.out.println("Vehicle engine started");
    }

    protected double calculateMileage() {
        return 0;
    }

    public void displayVehicleDetails() {
        System.out.println("General Vehicle");
    }

    public final void serviceVehicle() {
        System.out.println("Vehicle servicing completed");
    }
}

class PetrolCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol engine started");
    }

    @Override
    public double calculateMileage() {
        return 20.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Petrol Car");
    }
}

class ElectricCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Electric motor activated");
    }

    @Override
    public double calculateMileage() {
        return 8.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Electric Car");
    }
}

class HybridCar extends Vehicle {

    @Override
    public void startEngine() {
        System.out.println("Petrol and Electric power activated");
    }

    @Override
    public double calculateMileage() {
        return 25.5;
    }

    @Override
    public void displayVehicleDetails() {
        System.out.println("Hybrid Car");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {

        Vehicle v;

        v = new PetrolCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre");
        v.displayVehicleDetails();
        v.serviceVehicle();

        System.out.println();

        v = new ElectricCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/kWh");
        v.displayVehicleDetails();

        System.out.println();

        v = new HybridCar();
        v.startEngine();
        System.out.println("Mileage: " + v.calculateMileage() + " km/litre (illustrative)");
        v.displayVehicleDetails();
    }
}
