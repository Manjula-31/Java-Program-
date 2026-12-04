
import java.util.Scanner;

class Node {
    int mass;
    int velocity;
    Node next;

    Node(int mass, int velocity) {
        this.mass = mass;
        this.velocity = velocity;
        this.next = null;
    }
}

public class TotalMomentum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            int mass = sc.nextInt();
            int velocity = sc.nextInt();

            Node newNode = new Node(mass, velocity);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int total = 0;
        Node current = head;

        while (current != null) {
            total += current.mass * current.velocity;
            current = current.next;
        }

        System.out.println(total);

        sc.close();
    }
}
