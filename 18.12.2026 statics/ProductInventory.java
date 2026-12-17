
class Product {

    int productId;
    String name;
    double price;

    static double taxPercentage = 18.0;

    // Static block initializes tax
    static {
        System.out.println("Inventory System Loaded");
        System.out.println("Initial Tax: 18%");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * taxPercentage / 100);
    }

    void display() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: Rs. " + price);
        System.out.println("Final Price: Rs. " +
                calculateFinalPrice(price));
    }
}

public class ProductInventory {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);
        Product p3 = new Product(103, "Headphones", 2000);

        System.out.println("\nBefore Tax Revision:");

        p1.display();
        p2.display();
        p3.display();

        // Update common tax
        Product.taxPercentage = 12.0;

        System.out.println("\nAfter Tax Revision: 12%");

        p1.display();
        p2.display();
        p3.display();

        System.out.println("Price without object: Rs. " +
                Product.calculateFinalPrice(1000));
    }
}
