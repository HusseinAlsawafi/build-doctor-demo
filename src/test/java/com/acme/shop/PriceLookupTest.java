package com.acme.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class PriceLookupTest {

    @Test
    void returnsCatalogPrice() {
        assertEquals(new BigDecimal("12.50"), new PriceLookup().price("SKU-1"));
    }

    // Deliberately flaky: the latency is random, so this timing assertion passes only about half the time.
    @Test
    void respondsWithinLatencyBudget() {
        long start = System.nanoTime();
        new PriceLookup().price("SKU-1");
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;
        assertTrue(elapsedMs < 50, "lookup took " + elapsedMs + " ms, budget is 50 ms");
    }
}
