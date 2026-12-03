package com.acme.shop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.Test;

class OrderServiceTest {

    private final OrderService service = new OrderService();

    private static OrderService.Line line(int quantity, String price) {
        return new OrderService.Line("SKU-1", quantity, new BigDecimal(price));
    }

    @Test
    void smallOrderPaysShipping() {
        assertEquals(new BigDecimal("24.99"), service.total(List.of(line(2, "10.00"))));
    }

    @Test
    void appliesBulkDiscount() {
        assertEquals(new BigDecimal("90.00"), service.total(List.of(line(10, "10.00"))));
    }

    @Test
    void bulkDiscountStartsExactlyAtThreshold() {
        assertEquals(new BigDecimal("1.00"), service.discount(List.of(line(10, "1.00"))));
        assertEquals(new BigDecimal("0.00"), service.discount(List.of(line(9, "1.00"))));
    }

    @Test
    void freeShippingFromFiftyDollars() {
        assertEquals(new BigDecimal("50.00"), service.total(List.of(line(5, "10.00"))));
    }
}
