package com.tech.tech203;

import java.util.Scanner;

public class StockInvestmentDecision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float previousPrice = scanner.nextFloat();
        float currentPrice = scanner.nextFloat();

        float percentageChange = ((currentPrice - previousPrice) / previousPrice) * 100;

        if (percentageChange > 10) {
            System.out.println("Buy");
        } else if (percentageChange < -5) {
            System.out.println("Sell");
        } else {
            System.out.println("Hold");
        }
        scanner.close();
    }
}