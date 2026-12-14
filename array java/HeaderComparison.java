
import java.util.Arrays;

public class HeaderComparison {

    public static int compareUnsignedHeaders(byte[] left, byte[] right) {
        return Arrays.compareUnsigned(left, right);
    }

    public static void main(String[] args) {

        byte[] header1 = {(byte) 200};
        byte[] header2 = {(byte) 50};
        byte[] header3 = {(byte) 127};

        int result1 = compareUnsignedHeaders(header1, header2);
        int result2 = compareUnsignedHeaders(header1, header3);

        System.out.println("Compare 200 and 50: " + result1);
        System.out.println("Compare 200 and 127: " + result2);

        // Unit-style assertions
        assert result1 > 0 : "200 should be greater than 50";
        assert result2 > 0 : "200 should be greater than 127";

        System.out.println("All assertions passed!");
    }
}
