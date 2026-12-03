package com.acme.shop;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** Prices an order: line totals, a 10% bulk discount from 10 items, and free shipping over $50. */
public class OrderService {

    public record Line(String sku, int quantity, BigDecimal unitPrice) {
    }

    static final int BULK_THRESHOLD = 10;
    static final BigDecimal BULK_DISCOUNT = new BigDecimal("0.10");
    static final BigDecimal FREE_SHIPPING_FROM = new BigDecimal("50.00");
    static final BigDecimal SHIPPING = new BigDecimal("4.99");

    public BigDecimal subtotal(List<Line> lines) {
        BigDecimal subtotal = BigDecimal.ZERO;
        for (Line line : lines) {
            subtotal = subtotal.add(line.unitPrice().multiply(BigDecimal.valueOf(line.quantity())));
        }
        return subtotal;
    }

    public BigDecimal discount(List<Line> lines) {
        int items = lines.stream().mapToInt(Line::quantity).sum();
        if (items >= BULK_THRESHOLD) {
            return subtotal(lines).multiply(BULK_DISCOUNT).setScale(2, RoundingMode.HALF_UP);
        }
        return BigDecimal.ZERO.setScale(2);
    }

    public BigDecimal total(List<Line> lines) {
        BigDecimal afterDiscount = subtotal(lines).subtract(discount(lines));
        BigDecimal shipping = afterDiscount.compareTo(FREE_SHIPPING_FROM) >= 0 ? BigDecimal.ZERO : SHIPPING;
        return afterDiscount.add(shipping).setScale(2, RoundingMode.HALF_UP);
    }
}
