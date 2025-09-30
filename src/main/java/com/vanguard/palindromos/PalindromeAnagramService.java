package com.vanguard.palindromos;

import java.text.Normalizer;
import java.util.*;

public class PalindromeAnagramService {

    /** Normaliza: minúsculas, sin acentos, solo [a-z0-9]. */
    public String normalize(String s) {
        if (s == null) return "";
        String nfd = Normalizer.normalize(s, Normalizer.Form.NFD)
                .toLowerCase(Locale.ROOT);
        // elimina marcas diacríticas (acentos) y todo lo no alfanumérico
        String noMarks = nfd.replaceAll("\\p{M}+", "");
        return noMarks.replaceAll("[^a-z0-9]", "");
    }

    /** Palíndromo ignorando espacios/acentos/signos/caso. */
    public boolean isPalindrome(String s) {
        String t = normalize(s);
        int i = 0, j = t.length() - 1;
        while (i < j) {
            if (t.charAt(i) != t.charAt(j)) return false;
            i++; j--;
        }
        return true;
    }

    /** Anagramas ignorando espacios/acentos/signos/caso. */
    public boolean areAnagrams(String a, String b) {
        String x = normalize(a), y = normalize(b);
        if (x.length() != y.length()) return false;
        char[] cx = x.toCharArray();
        char[] cy = y.toCharArray();
        Arrays.sort(cx);
        Arrays.sort(cy);
        return Arrays.equals(cx, cy);
    }

    /** Agrupa anagramas: key = forma canónica (ordenada) de la normalizada. */
    public Map<String, List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            String norm = normalize(w);
            char[] arr = norm.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
        }
        return groups;
    }
}
