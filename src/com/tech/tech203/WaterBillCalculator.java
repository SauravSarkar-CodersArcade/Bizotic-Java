package com.tech.tech203;

import java.util.Scanner;

public class WaterBillCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of litres consumed: ");
        int litres = scanner.nextInt();
        double bill = 0.0;

        if (litres > 100) {
            bill += 100 * 2.0;
            litres -= 100;
        } else {
            bill += litres * 2.0;
            litres = 0;
        }

        if (litres > 0) {
            if (litres > 400) {
                bill += 400 * 1.5;
                litres -= 400;
            } else {
                bill += litres * 1.5;
                litres = 0;
            }
        }

        if (litres > 0) {
            bill += litres * 1.0;
        }

        System.out.println("Total Water Bill: ₹" + bill);
        scanner.close();
    }
}