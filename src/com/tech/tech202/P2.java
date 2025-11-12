package com.tech.tech202;

import java.util.Scanner;

public class P2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int copies = in.nextInt();
        int SP = in.nextInt();
        int CP = in.nextInt();
        int profit = copies * (SP - CP) - 100;
        System.out.println(profit);
    }
}
