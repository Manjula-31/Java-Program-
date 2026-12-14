
import java.util.Arrays;

public class EventQueue {

    public static String[] growQueue(String[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity must be greater");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        String[] current = {"Event1", "Event2", "Event3"};

        String[] result = growQueue(current, 6);

        System.out.println("Expanded Queue: " + Arrays.toString(result));
    }
}
