package com.tech.tech204;

import java.util.Scanner;

class Main {
    public static boolean isNonPrime(int digit) {
        if (digit == 0 || digit == 1) {
            return true;
        }
        for (int i = 2; i < digit; i++) {
            if (digit % i == 0) {
                return true;
            }
        }
        return false;
    }

    public static int fun(int n) {
        int digit, sum = 0;
        while (n != 0) {
            digit = n % 10;
            n = n / 10;
            if (isNonPrime(digit)) {
                sum += digit;
            }
        }
        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(fun(n));
    }
}