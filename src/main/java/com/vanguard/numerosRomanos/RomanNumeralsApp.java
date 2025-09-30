package com.vanguard.numerosRomanos;

import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Scanner;

public class RomanNumeralsApp {

    private static final DecimalFormat DF = new DecimalFormat("#.####");

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        RomanNumeralsService svc = new RomanNumeralsService();

        System.out.println("\n=== Conversor Números Romanos ↔ Enteros ===");
        while (true) {
            System.out.println("1) Romano → Entero");
            System.out.println("2) Entero → Romano");
            System.out.println("0) Salir");
            System.out.print("Elige: ");

            String line = sc.nextLine().trim();
            if (line.equals("0")) {
                System.out.println("¡Listo! Bye.");
                sc.close();
                return;
            } else if (line.equals("1")) {
                System.out.print("Romano (ej. MCMXCIX): ");
                String r = sc.nextLine();
                try {
                    int val = svc.romanToInt(r);
                    System.out.println("Resultado: " + r + " = " + val);
                } catch (IllegalArgumentException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            } else if (line.equals("2")) {
                System.out.print("Entero (1..3999): ");
                String n = sc.nextLine().trim();
                try {
                    int val = Integer.parseInt(n);
                    String roman = svc.intToRoman(val);
                    System.out.println("Resultado: " + DF.format(val) + " = " + roman);
                } catch (NumberFormatException ex) {
                    System.out.println("Error: ingresa un entero válido.");
                } catch (IllegalArgumentException ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            } else {
                System.out.println("Opción inválida.");
            }
        }
    }
}
