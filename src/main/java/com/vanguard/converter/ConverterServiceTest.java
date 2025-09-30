package com.vanguard.converter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ConverterServiceTest {

    private ConverterService svc;
    private static final double EPS = 1e-9;

    @BeforeEach
    void setUp() { svc = new ConverterService(); }

    // --- Temperatura ---
    @Test
    void cToF_100_is_212() {
        assertEquals(212.0, svc.cToF(100.0), EPS);
    }

    @Test
    void fToC_32_is_0() {
        assertEquals(0.0, svc.fToC(32.0), EPS);
    }

    // --- Longitud ---
    @Test
    void kmToMi_1km() {
        assertEquals(0.621371192, svc.kmToMi(1.0), 1e-6);
    }

    @Test
    void miToKm_1mi() {
        assertEquals(1.609344, svc.miToKm(1.0), EPS);
    }

    // --- Masa ---
    @Test
    void kgToLb_1kg() {
        assertEquals(2.20462262185, svc.kgToLb(1.0), EPS);
    }

    @Test
    void lbToKg_1lb() {
        assertEquals(0.45359237, svc.lbToKg(1.0), 1e-8);
    }

}
