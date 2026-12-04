import java.util.Scanner;

class Billing {

    // Convert rupees into paise
    long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");

        long rupee = Long.parseLong(parts[0]);
        long paise = 0;

        if (parts.length > 1) {
            String decimal = parts[1];

            if (decimal.length() == 1) {
                decimal = decimal + "0";
            }

            paise = Long.parseLong(decimal);
        }

        return rupee * 100 + paise;
    }

    // Apply discount
    long applyDiscount(long paise, int percent) {
        return (paise * (100 - percent) + 50) / 100;
    }

    // Add GST
    long addGst(long paise, int rate) {
        return (paise * (100 + rate) + 50) / 100;
    }

    // Convert paise into rupees format
    String format(long paise) {
        return "Rs. " + (paise / 100) + "." +
               String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        Billing b = new Billing();
        Scanner sc = new Scanner(System.in);

        // Demonstrate exact addition
        long a = b.toPaise("0.10");
        long c = b.toPaise("0.20");

        long sum = a + c;

        System.out.println("0.10 + 0.20 = " + b.format(sum));

        // Get three item prices
        long total = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter item " + i + " price: ");
            String price = sc.nextLine();

            total = total + b.toPaise(price);
        }

        System.out.println("Original Bill: " + b.format(total));

        // Apply 12% discount
        long discounted = b.applyDiscount(total, 12);

        System.out.println("After 12% Discount: " +
                           b.format(discounted));

        // Add 18% GST
        long finalBill = b.addGst(discounted, 18);

        System.out.println("After 18% GST: " +
                           b.format(finalBill));

        sc.close();
    }
}
