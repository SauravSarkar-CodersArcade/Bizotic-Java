package com.tech.tech203;

import java.util.Scanner;

public class CopartnersInTrain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int berthNumber = sc.nextInt();

        String[] berths = {"LB", "MB", "UB", "LB", "MB", "UB", "SL", "SU"};
        int compartment = (berthNumber - 1) / 8;
        int positionInCompartment = (berthNumber - 1) % 8;

        int partnerBerthNumber;
        switch (positionInCompartment) {
            case 0:
            case 1:
            case 2:
                partnerBerthNumber = berthNumber + 3; break;
            case 3:
            case 4:
            case 5:
                partnerBerthNumber = berthNumber - 3; break;
            case 6: partnerBerthNumber = berthNumber + 1; break;
            case 7: partnerBerthNumber = berthNumber - 1; break;
            default: partnerBerthNumber = berthNumber; break;
        }

        int partnerPosition = (partnerBerthNumber - 1) % 8;
        String berthType = berths[partnerPosition];
        System.out.println(partnerBerthNumber + berthType);
        sc.close();
    }
}