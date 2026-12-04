
import java.util.Arrays;

class Booking {

    private String guestName;
    private int roomNumber;
    private String[] services;

    // Constructor with defensive copy
    Booking(String guestName, int roomNumber, String[] services) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.services = Arrays.copyOf(services, services.length);
    }

    // Copy constructor
    Booking(Booking b) {
        this(b.guestName, b.roomNumber, b.services);
    }

    // Getter returns a copy
    public String[] getServices() {
        return Arrays.copyOf(services, services.length);
    }

    // Display booking details
    public void display() {
        System.out.println("Guest Name: " + guestName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Services: " + Arrays.toString(services));
        System.out.println("--------------------------");
    }
}

public class BookingTest {
    public static void main(String[] args) {

        // Original array
        String[] services = {"Spa", "Breakfast", "Swimming"};

        // Create booking
        Booking b1 = new Booking("Arun", 101, services);

        System.out.println("Original Booking:");
        b1.display();

        // Attempt 1: Change original array
        services[0] = "Gym";

        System.out.println("After changing original array:");
        b1.display();

        // Attempt 2: Change array returned by getter
        String[] copiedServices = b1.getServices();
        copiedServices[1] = "Lunch";

        System.out.println("After changing getter array:");
        b1.display();

        // Copy constructor
        Booking b2 = new Booking(b1);

        System.out.println("Copied Booking:");
        b2.display();
    }
}
