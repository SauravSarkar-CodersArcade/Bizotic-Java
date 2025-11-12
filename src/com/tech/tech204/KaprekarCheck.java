package com.tech.tech204;

public class KaprekarCheck {

    // Returns true if n is a Kaprekar number (base 10)
    public static boolean isKaprekar(long n) {
        if (n < 0) return false; // only non-negative integers considered
        long sq = n * n;
        int d = numDigits(n);

        long pow10 = 1;
        for (int i = 0; i < d; i++) pow10 *= 10;

        long right = sq % pow10;
        long left = sq / pow10;

        // Common definition: allow left to be 0 (so 1 counts), but require right to be >= 0.
        return (left + right) == n;
    }

    // Helper: number of digits in n (n >= 0)
    private static int numDigits(long n) {
        if (n == 0) return 1;
        int digits = 0;
        while (n > 0) {
            digits++;
            n /= 10;
        }
        return digits;
    }

    public static void main(String[] args) {
        // Test some known Kaprekar numbers and a range
        long[] examples = {1, 9, 45, 55, 99, 297, 703, 999, 2223, 2728, 4879};
        System.out.println("Examples:");
        for (long x : examples) {
            System.out.printf("%d -> %b%n", x, isKaprekar(x));
        }

        System.out.println("\nKaprekar numbers up to 10000:");
        int found = 0;
        for (int i = 0; i <= 10000; i++) {
            if (isKaprekar(i)) {
                System.out.print(i + " ");
                found++;
                if (found % 10 == 0) System.out.println();
            }
        }
        System.out.println();
    }
}
