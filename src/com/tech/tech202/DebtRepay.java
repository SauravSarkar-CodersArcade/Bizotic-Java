package com.tech.tech202;

import java.util.Scanner;

public class DebtRepay {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double P = scanner.nextDouble();
        double R = scanner.nextDouble();
        double T = scanner.nextDouble();

        double interest = (P * R * T) / 100;
        double amount = P + interest;
        double discount = interest * 0.02;
        double finalSettlement = amount - discount;

        System.out.printf("%.2f\n", interest);
        System.out.printf("%.2f\n", amount);
        System.out.printf("%.2f\n", discount);
        System.out.printf("%.2f\n", finalSettlement);

        scanner.close();
    }
}