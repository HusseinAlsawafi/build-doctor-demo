package com.acme.shop;

import java.math.BigDecimal;
import java.util.concurrent.ThreadLocalRandom;

/** Looks up a product's price from a (simulated) remote catalog whose latency varies between 0 and 100 ms. */
public class PriceLookup {

    public BigDecimal price(String sku) {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(0, 100));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return new BigDecimal("12.50");
    }
}
