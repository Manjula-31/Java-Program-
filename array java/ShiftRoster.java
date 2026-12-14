
import java.util.Arrays;
import java.util.List;

public class ShiftRoster {

    public static void resetShiftRoster(String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
    }

    public static void main(String[] args) {

        String[] roster = {"Manager", "Worker", "Supervisor"};

        resetShiftRoster(roster, "OPEN");

        List<String> list = Arrays.asList(roster);

        System.out.println("Reset Roster: " + list);

        // Modify an element
        list.set(1, "Worker");

        System.out.println("Updated Roster: "
                + Arrays.toString(roster));

        // Test add operation
        try {
            list.add("Manager");
        } catch (UnsupportedOperationException e) {
            System.out.println("Add operation not allowed!");
        }
    }
}
