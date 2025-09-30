package com.vanguard.randomNumber;

import java.util.Random;
import java.util.Scanner;

public class GuessGameApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rng = new Random();

        final int min = 1, max = 100, maxAttempts = 7;
        int secret = rng.nextInt((max - min) + 1) + min;

        System.out.printf("%n-- Adivina el número --%nRango [%d, %d], intentos: %d%n",
                min, max, maxAttempts);

        for (int i = 1; i <= maxAttempts; i++) {
            int guess = readInt(sc, "Intento " + i + " → ");
            if (guess < min || guess > max) {
                System.out.printf("Fuera de rango (%d-%d). No cuenta.%n", min, max);
                i--; // no consumimos intento si está fuera de rango
                continue;
            }
            if (guess == secret) {
                System.out.printf("¡Correcto! Era %d. Ganaste en %d intento(s).%n", secret, i);
                sc.close();
                return;
            }
            System.out.println(guess < secret ? "Más alto ↑" : "Más bajo ↓");
        }
        System.out.printf("Perdiste. El número era %d.%n", secret);
        sc.close();
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Número inválido. Intenta de nuevo.");
            }
        }
    }
}
