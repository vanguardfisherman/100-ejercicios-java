package com.vanguard.numerosRomanos;

import java.util.Locale;
import java.util.regex.Pattern;

public class RomanNumeralsService {

    // Rango canónico que soportaremos: 1..3999
    private static final int MIN = 1;
    private static final int MAX = 3999;

    // Regex de forma canónica (evita repeticiones inválidas y resta no permitida)
    // M{0,3} (0-3000), luego centenas, decenas e unidades con reglas válidas.
    private static final Pattern CANONICAL =
            Pattern.compile("^M{0,3}(CM|CD|D?C{0,3})" +
                    "(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$");

    // Tablas para int -> romano (greedy)
    private static final int[]    VALUES = {1000,900,500,400,100, 90, 50, 40, 10,  9,  5,  4, 1};
    private static final String[] ROMANS = {"M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I"};

    /** Convierte entero (1..3999) a romano canónico. */
    public String intToRoman(int num) {
        if (num < MIN || num > MAX) {
            throw new IllegalArgumentException("Fuera de rango (1-3999). Recibido: " + num);
        }
        StringBuilder sb = new StringBuilder();
        int restante = num;
        for (int i = 0; i < VALUES.length; i++) {
            while (restante >= VALUES[i]) {
                sb.append(ROMANS[i]);
                restante -= VALUES[i];
            }
        }
        return sb.toString();
    }

    /** Convierte romano canónico a entero (valida formato). */
    public int romanToInt(String romanRaw) {
        if (romanRaw == null) throw new IllegalArgumentException("Valor nulo");
        String roman = romanRaw.trim().toUpperCase(Locale.ROOT);
        if (roman.isEmpty()) throw new IllegalArgumentException("Cadena vacía");

        // Validación de forma canónica (rechaza cosas como 'IIII', 'VX', 'IC', etc.)
        if (!CANONICAL.matcher(roman).matches()) {
            throw new IllegalArgumentException("Romano inválido o no canónico: " + romanRaw);
        }

        // Parse greedy: intenta pares restativos primero (CM, CD, XC, XL, IX, IV)
        int i = 0, total = 0;
        while (i < roman.length()) {
            // Probar pares restativos
            if (i + 1 < roman.length()) {
                String two = roman.substring(i, i + 2);
                int valTwo = valueOf(two);
                if (valTwo > 0) {
                    total += valTwo;
                    i += 2;
                    continue;
                }
            }
            // Probar un solo símbolo
            String one = roman.substring(i, i + 1);
            int valOne = valueOf(one);
            if (valOne <= 0) {
                throw new IllegalArgumentException("Símbolo romano desconocido en: " + one);
            }
            total += valOne;
            i += 1;
        }
        // El regex ya garantiza que total estará dentro del rango.
        return total;
    }

    /** Devuelve el valor de un símbolo o par restativo, o 0 si no aplica. */
    private int valueOf(String token) {
        return switch (token) {
            case "M"  -> 1000;
            case "CM" -> 900;
            case "D"  -> 500;
            case "CD" -> 400;
            case "C"  -> 100;
            case "XC" -> 90;
            case "L"  -> 50;
            case "XL" -> 40;
            case "X"  -> 10;
            case "IX" -> 9;
            case "V"  -> 5;
            case "IV" -> 4;
            case "I"  -> 1;
            default   -> 0;
        };
    }
}
