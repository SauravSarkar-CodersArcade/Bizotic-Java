package com.tech.tech203;

import java.util.Scanner;

class Time {
    public static void main(String args[]) {
        Scanner ob = new Scanner(System.in);
        double n, v1, v2, t1, t2;
        n = ob.nextDouble();
        v1 = ob.nextDouble();
        v2 = ob.nextDouble();
        t1 = (Math.sqrt(2) * n) / v1;
        t2 = (2 * n) / v2;
        if (t1 > t2)
            System.out.println("Elevator");
        else
            System.out.println("Stairs");
    }
}