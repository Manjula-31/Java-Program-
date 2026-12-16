
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        System.out.println("Product Constructor Called");
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warrantyMonths;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warrantyMonths, String brand) {

        super(id, name, price);

        this.warrantyMonths = warrantyMonths;
        this.brand = brand;

        System.out.println("ElectronicProduct Constructor Called");
    }

    // Adds 18% GST
    double finalPrice() {
        double gst = price * 18 / 100;
        return super.finalPrice() + gst;
    }
}

class Smartphone extends ElectronicProduct {
    int ram;
    int storage;
    int battery;
    double exchangeDiscount;

    Smartphone(int id, String name, double price,
               int warrantyMonths, String brand,
               int ram, int storage, int battery,
               double exchangeDiscount) {

        super(id, name, price, warrantyMonths, brand);

        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
        this.exchangeDiscount = exchangeDiscount;

        System.out.println("Smartphone Constructor Called");
    }

    // Applies exchange discount after GST
    double finalPrice() {
        return super.finalPrice() - exchangeDiscount;
    }

    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name: " + name);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println("Warranty: " + warrantyMonths + " Months");
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("Battery: " + battery + " mAh");
        System.out.println("Exchange Discount: " + exchangeDiscount);
        System.out.println("Final Price: " + finalPrice());
    }
}

public class OnlineShopping {
    public static void main(String[] args) {

        Smartphone s1 = new Smartphone(
            101, "Smartphone", 20000,
            12, "Samsung",
            8, 128, 5000,
            2000
        );

        System.out.println("\n--- Smartphone Details ---");
        s1.display();
    }
}

