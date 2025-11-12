package com.tech.tech204;

import java.util.Scanner;

class TeamEvent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num < 10) {
            System.out.println("Invalid Input");
        } else {
            int lastDigit = num % 10;
            int firstDigit = num;
            while (firstDigit >= 10) {
                firstDigit = firstDigit / 10;
            }
            System.out.println(Math.abs(firstDigit - lastDigit));
        }
    }
}