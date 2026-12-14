
import java.util.Arrays;

public class TimestampSearch {

    public static int findOrInsertionSlot(
            long[] timestamps, int fromIndex, int toIndex, long targetKey) {

        int result = Arrays.binarySearch(
                timestamps, fromIndex, toIndex, targetKey);

        if (result >= 0) {
            return result;
        }

        return -(result + 1);
    }

    public static void main(String[] args) {

        long[] timestamps = {100, 200, 300, 400, 500, 600};

        int result = findOrInsertionSlot(timestamps, 1, 5, 350);

        System.out.println("Insertion Index: " + result);
    }
}
