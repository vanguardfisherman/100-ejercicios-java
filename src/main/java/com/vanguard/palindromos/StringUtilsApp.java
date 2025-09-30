package com.vanguard.palindromos;

import java.util.*;

public class StringUtilsApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PalindromeAnagramService svc = new PalindromeAnagramService();

        System.out.println("\n=== Utilidades de String: Palíndromos y Anagramas ===");
        while (true) {
            System.out.println("1) ¿Es palíndromo?");
            System.out.println("2) ¿Son anagramas? (pares)");
            System.out.println("3) Agrupar anagramas (lista separada por comas)");
            System.out.println("0) Salir");
            System.out.print("Elige: ");

            String op = sc.nextLine().trim();
            switch (op) {
                case "1" -> {
                    System.out.print("Frase/palabra: ");
                    String s = sc.nextLine();
                    System.out.println(svc.isPalindrome(s)
                            ? "✅ Es palíndromo (ignorando acentos/espacios/signos)."
                            : "❌ No es palíndromo.");
                }
                case "2" -> {
                    System.out.print("Texto A: ");
                    String a = sc.nextLine();
                    System.out.print("Texto B: ");
                    String b = sc.nextLine();
                    System.out.println(svc.areAnagrams(a, b)
                            ? "✅ Son anagramas (ignorando acentos/espacios/signos)."
                            : "❌ No son anagramas.");
                }
                case "3" -> {
                    System.out.print("Lista (separada por comas): ");
                    String line = sc.nextLine();
                    List<String> words = Arrays.stream(line.split(","))
                            .map(String::trim)
                            .filter(s -> !s.isEmpty())
                            .toList();
                    var groups = svc.groupAnagrams(words);
                    if (groups.isEmpty()) {
                        System.out.println("No hay elementos.");
                    } else {
                        System.out.println("Grupos de anagramas:");
                        int idx = 1;
                        for (var entry : groups.entrySet()) {
                            System.out.printf("%d) %s%n", idx++, entry.getValue());
                        }
                    }
                }
                case "0" -> {
                    System.out.println("Bye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opción inválida.");
            }
            System.out.println();
        }
    }
}
