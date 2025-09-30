package com.vanguard.converter;

public class ConverterService {
    // Constantes
    public static final double M_PER_MILE = 1609.344;
    public static final double KM_PER_MILE = 1.609344;
    public static final double LB_PER_KG = 2.20462262185;
    public static final double KELVIN_OFFSET = 273.15;

    // --- Temperatura ---
    public double cToF(double c) { return c * 9.0 / 5.0 + 32.0; }
    public double fToC(double f) { return (f - 32.0) * 5.0 / 9.0; }
    public double cToK(double c) { return c + KELVIN_OFFSET; }
    public double kToC(double k) { return k - KELVIN_OFFSET; }
    public double fToK(double f) { return (f - 32.0) * 5.0 / 9.0 + KELVIN_OFFSET; }
    public double kToF(double k) { return (k - KELVIN_OFFSET) * 9.0 / 5.0 + 32.0; }

    // --- Longitud ---
    public double mToKm(double m) { return m / 1000.0; }
    public double kmToM(double km) { return km * 1000.0; }
    public double mToMi(double m) { return m / M_PER_MILE; }
    public double miToM(double mi) { return mi * M_PER_MILE; }
    public double kmToMi(double km) { return km / KM_PER_MILE; }
    public double miToKm(double mi) { return mi * KM_PER_MILE; }

    // --- Masa ---
    public double gToKg(double g) { return g / 1000.0; }
    public double kgToG(double kg) { return kg * 1000.0; }
    public double kgToLb(double kg) { return kg * LB_PER_KG; }
    public double lbToKg(double lb) { return lb / LB_PER_KG; }
}
