
public class Billing {

    // Convert rupees into paise without using double
    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long rupeePart = Long.parseLong(parts[0]);
        long paisePart = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1) {
                decimal += "0";
            }

            paisePart = Long.parseLong(decimal);
        }

        return rupeePart * 100 + paisePart;
    }

    // Apply discount and round to nearest paisa
    static long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST and round to nearest paisa
    static long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    static String format(long paise) {
        return "Rs. " + (paise / 100) + "."
                + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        // Exact calculation of 0.1 + 0.2
        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        // Three items
        long item1 = toPaise("100.00");
        long item2 = toPaise("200.00");
        long item3 = toPaise("300.00");

        long total = item1 + item2 + item3;

        System.out.println("Original Total: " + format(total));

        // Apply 12% discount
        long discounted = applyDiscount(total, 12);

        System.out.println("After 12% Discount: " + format(discounted));

        // Add 18% GST
        long finalBill = addGst(discounted, 18);

        System.out.println("Final Bill: " + format(finalBill));
    }
}
