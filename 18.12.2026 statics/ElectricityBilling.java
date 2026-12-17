
class Consumer {

    int consumerNumber;
    int units;

    static double pricePerUnit = 5.50;

    Consumer(int consumerNumber, int units) {
        this.consumerNumber = consumerNumber;
        this.units = units;
    }

    static double calculateBill(int units) {
        return units * pricePerUnit;
    }

    void display() {
        System.out.println("Consumer Number: " + consumerNumber);
        System.out.println("Units: " + units);
        System.out.println("Bill Amount: Rs. " +
                calculateBill(units));
    }
}

public class ElectricityBilling {
    public static void main(String[] args) {

        Consumer c1 = new Consumer(1001, 100);
        Consumer c2 = new Consumer(1002, 200);
        Consumer c3 = new Consumer(1003, 150);

        System.out.println("Initial Rate: Rs. 5.50");
        c1.display();
        c2.display();
        c3.display();

        Consumer.pricePerUnit = 7.00;

        System.out.println("\nUpdated Rate: Rs. 7.00");

        c1.display();
        c2.display();
        c3.display();

        System.out.println("Bill without object: Rs. " +
                Consumer.calculateBill(300));
    }
}
