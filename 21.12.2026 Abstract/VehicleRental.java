
abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String number, double rate) {
        registrationNumber = number;
        rentalRate = rate;
    }

    abstract double calculateRental(int days);

    void displayDetails() {
        System.out.println("Registration Number: " + registrationNumber);
        System.out.println("Rental Rate: " + rentalRate);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days + 100;
    }
}

public class VehicleRental {
    public static void main(String[] args) {

        Vehicle v;

        v = new Car("TN37AB1234", 2000);
        v.displayDetails();
        System.out.println("Car Rental: " + v.calculateRental(3));

        System.out.println();

        v = new Bike("TN37CD5678", 500);
        v.displayDetails();
        System.out.println("Bike Rental: " + v.calculateRental(3));
    }
}
