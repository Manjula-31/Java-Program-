
class Customer {

    int customerId;
    String name;
    int cartProducts;

    static int totalProducts = 0;

    Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.cartProducts = 0;
    }

    void addProduct(int quantity) {
        cartProducts += quantity;
        totalProducts += quantity;
    }

    void display() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);
        System.out.println("Cart Products: " + cartProducts);
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {

        Customer c1 = new Customer(101, "Arun");
        Customer c2 = new Customer(102, "Priya");
        Customer c3 = new Customer(103, "Kumar");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}
