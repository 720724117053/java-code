
class TypePromotionLab {

    // Method to print value and actual type
    static void show(Object o) {
        System.out.println("Value: " + o);
        System.out.println("Type: " + o.getClass().getSimpleName());
        System.out.println();
    }

    public static void main(String[] args) {

        // 1. byte + byte yields int
        byte a = 10;
        byte b = 20;

        show(a + b);

        // 2. char + int yields int
        char ch = 'A';
        int num = 5;

        show(ch + num);

        // 3. Compound assignment silently truncates
        int x = 10;

        x *= 2.5;

        show(x);

        // 4. Integer division
        int p = 10;
        int q = 3;

        show(p / q);

        // Floating-point division
        show((double) p / q);

        // 5. int to float loses precision
        int big = 16777217;

        float f = big;

        show(f);

        System.out.println("Original int: " + big);
        System.out.println("Converted float: " + f);
    }
}
