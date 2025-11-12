package com.tech.tech201;

import java.util.Scanner;

public class MagicBoard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the digits:");

        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();
        int fourth = scanner.nextInt();

        System.out.println(first + "-" + (char) first);
        System.out.println(second + "-" + (char) second);
        System.out.println(third + "-" + (char) third);
        System.out.println(fourth + "-" + (char) fourth);

        scanner.close();
    }
}