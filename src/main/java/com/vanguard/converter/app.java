package com.vanguard.converter;

import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * CLI que agrupa varias conversiones de unidades (temperatura, longitud y masa).
 * Mantenerlo todo en una sola clase simplifica el ejercicio, pero aun así separamos
 * la lógica en menús y utilidades para que sea más fácil de seguir.
 */
public class app {

    /** Formato común para todas las salidas numéricas. */
    private static final DecimalFormat DF = new DecimalFormat("#.####");
    /** Servicio con las reglas de negocio para convertir unidades. */
    private static final ConverterService svc = new ConverterService();

    /**
     * Lanza el menú principal y delega en los submenús según la selección del usuario.
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); // puntito decimal
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== CONVERSOR DE UNIDADES ===");
            System.out.println("1) Temperatura (??C, ??F, K)");
            System.out.println("2) Longitud (m, km, mi)");
            System.out.println("3) Masa (g, kg, lb)");
            System.out.println("0) Salir");
            System.out.print("Elige: ");

            int op = readInt(sc);
            switch (op) {
                case 1 -> menuTemperatura(sc);
                case 2 -> menuLongitud(sc);
                case 3 -> menuMasa(sc);
                case 0 -> {
                    System.out.println("??Listo! Bye.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Opci??n involida.");
            }
        }
    }

    // ---------- MEN?sS ----------
    /** Muestra las opciones de temperatura y ejecuta la conversión pedida. */
    private static void menuTemperatura(Scanner sc) {
        System.out.println("\n-- Temperatura --");
        System.out.println("1) ??C -> ??F");
        System.out.println("2) ??F -> ??C");
        System.out.println("3) ??C -> K");
        System.out.println("4) K  -> ??C");
        System.out.println("5) ??F -> K");
        System.out.println("6) K  -> ??F");
        System.out.print("Elige: ");
        int op = readInt(sc);

        double in, out;
        switch (op) {
            case 1 -> { in = readDouble(sc, "??C: "); out = svc.cToF(in); print(in, "??C", out, "??F"); }
            case 2 -> { in = readDouble(sc, "??F: "); out = svc.fToC(in); print(in, "??F", out, "??C"); }
            case 3 -> { in = readDouble(sc, "??C: "); out = svc.cToK(in); print(in, "??C", out, "K"); }
            case 4 -> { in = readDouble(sc, "K: ");  out = svc.kToC(in); print(in, "K",  out, "??C"); }
            case 5 -> { in = readDouble(sc, "??F: "); out = svc.fToK(in); print(in, "??F", out, "K"); }
            case 6 -> { in = readDouble(sc, "K: ");  out = svc.kToF(in); print(in, "K",  out, "??F"); }
            default -> System.out.println("Opci??n involida.");
        }
    }

    /** Presenta las conversiones disponibles para longitudes. */
    private static void menuLongitud(Scanner sc) {
        System.out.println("\n-- Longitud --");
        System.out.println("1) m  -> km");
        System.out.println("2) km -> m");
        System.out.println("3) m  -> mi");
        System.out.println("4) mi -> m");
        System.out.println("5) km -> mi");
        System.out.println("6) mi -> km");
        System.out.print("Elige: ");
        int op = readInt(sc);

        double in, out;
        switch (op) {
            case 1 -> { in = readDouble(sc, "m: ");  out = mToKm(in);  print(in, "m",  out, "km"); }
            case 2 -> { in = readDouble(sc, "km: "); out = kmToM(in);  print(in, "km", out, "m"); }
            case 3 -> { in = readDouble(sc, "m: ");  out = mToMi(in);  print(in, "m",  out, "mi"); }
            case 4 -> { in = readDouble(sc, "mi: "); out = miToM(in);  print(in, "mi", out, "m"); }
            case 5 -> { in = readDouble(sc, "km: "); out = kmToMi(in); print(in, "km", out, "mi"); }
            case 6 -> { in = readDouble(sc, "mi: "); out = miToKm(in); print(in, "mi", out, "km"); }
            default -> System.out.println("Opci??n involida.");
        }
    }

    /** Gestiona las conversiones de masa disponibles. */
    private static void menuMasa(Scanner sc) {
        System.out.println("\n-- Masa --");
        System.out.println("1) g  -> kg");
        System.out.println("2) kg -> g");
        System.out.println("3) kg -> lb");
        System.out.println("4) lb -> kg");
        System.out.print("Elige: ");
        int op = readInt(sc);

        double in, out;
        switch (op) {
            case 1 -> { in = readDouble(sc, "g: ");  out = gToKg(in);  print(in, "g",  out, "kg"); }
            case 2 -> { in = readDouble(sc, "kg: "); out = kgToG(in);  print(in, "kg", out, "g"); }
            case 3 -> { in = readDouble(sc, "kg: "); out = kgToLb(in); print(in, "kg", out, "lb"); }
            case 4 -> { in = readDouble(sc, "lb: "); out = lbToKg(in); print(in, "lb", out, "kg"); }
            default -> System.out.println("Opci??n involida.");
        }
    }

    // Temperatura
    private static double cToF(double c) { return c * 9.0 / 5.0 + 32.0; }
    private static double fToC(double f) { return (f - 32.0) * 5.0 / 9.0; }
    private static double cToK(double c) { return c + 273.15; }
    private static double kToC(double k) { return k - 273.15; }
    private static double fToK(double f) { return (f - 32.0) * 5.0 / 9.0 + 273.15; }
    private static double kToF(double k) { return (k - 273.15) * 9.0 / 5.0 + 32.0; }

    // Longitud
    private static double mToKm(double m) { return m / 1000.0; }
    private static double kmToM(double km) { return km * 1000.0; }
    private static double mToMi(double m) { return m / 1609.344; }
    private static double miToM(double mi) { return mi * 1609.344; }
    private static double kmToMi(double km) { return km / 1.609344; }
    private static double miToKm(double mi) { return mi * 1.609344; }

    // Masa
    private static double gToKg(double g) { return g / 1000.0; }
    private static double kgToG(double kg) { return kg * 1000.0; }
    private static double kgToLb(double kg) { return kg * 2.20462262185; }
    private static double lbToKg(double lb) { return lb / 2.20462262185; }

    // ---------- UTIL ----------
    /**
     * Lee un entero desde consola, repitiendo hasta que el usuario introduzca un valor válido.
     */
    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Ngmero involido, intenta de nuevo: ");
            }
        }
    }

    /**
     * Pide un número decimal y maneja los errores de formato hasta obtener un valor correcto.
     */
    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException | InputMismatchException e) {
                System.out.println("Valor involido. Ej: 12.5");
            }
        }
    }

    /**
     * Muestra el resultado formateado uniformemente con sus unidades de entrada y salida.
     */
    private static void print(double in, String uIn, double out, String uOut) {
        System.out.println("Resultado: " + DF.format(in) + " " + uIn + " = " + DF.format(out) + " " + uOut);
    }
}