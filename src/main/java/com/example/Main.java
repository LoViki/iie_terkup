package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        System.out.println("Lovas Viktor 2026-11-26");
        System.out.println(" kör alapú kúp térfogata");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sugar: ");
        String radiusStr = scanner.nextLine();
        double r = Double.parseDouble(radiusStr);

        System.out.println("Magassag: ");
        String heightStr = scanner.nextLine();
        double h = Double.parseDouble(heightStr);

        double volume = (1./3) * Math.pow(r, 2) * // azért "1./3, mert a ponttal már nem egész oszts lesz"
        Math.PI * h;

        System.out.println("Térfogat: " + volume );

        scanner.close();

   }
}