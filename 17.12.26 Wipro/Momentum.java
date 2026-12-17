
import java.util.*;

public class Momentum {

    static class Node {
        int mass, velocity;
        Node next;

        Node(int m, int v) {
            mass = m;
            velocity = v;
            next = null;
        }
    }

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

        int momentum = 0;
        Node temp = head;

        while (temp != null) {
            momentum += temp.mass * temp.velocity;
            temp = temp.next;
        }

        System.out.println(momentum);
        sc.close();
    }
}
