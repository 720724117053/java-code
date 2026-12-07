
class NumberSwap {

    // a) Swap two numbers using XOR
    static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    // b) Check whether a number is power of 2
    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    // c) Count set bits
    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    // d) Check odd or even
    static boolean isOdd(int n) {
        return (n & 1) == 1;
    }

    // e) Multiply by 8
    static int multiplyBy8(int n) {
        return n << 3;
    }

    // Divide by 4
    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        int[] numbers = {1, 2, 4, 7, 8, 15, -8};

        for (int n : numbers) {

            System.out.println("\nNumber: " + n);

            System.out.println("Power of 2: " +
                    isPowerOfTwo(n));

            System.out.println("Set Bits: " +
                    countSetBits(n));

            System.out.println("Odd: " +
                    isOdd(n));

            System.out.println("Multiply by 8: " +
                    multiplyBy8(n));

            System.out.println("Divide by 4: " +
                    divideBy4(n));
        }

        int x = -8;

        System.out.println("\nRight Shift (>>): " + (x >> 2));
        System.out.println("Unsigned Right Shift (>>>): " + (x >>> 2));
    }
}
