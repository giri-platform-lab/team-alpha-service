package com.teamalpha.orders;

import org.junit.Test;
import static org.junit.Assert.*;

public class OrderServiceTest {

    @Test
    public void testCreateOrder() {
        OrderService service = new OrderService();
        String result = service.createOrder("C-1001", "Checking Account");
        assertTrue(result.contains("C-1001"));
        assertTrue(result.contains("Checking Account"));
    }

    @Test
    public void testGetOrderStatus() {
        OrderService service = new OrderService();
        String result = service.getOrderStatus("ORD-5001");
        assertEquals("Order ORD-5001 is PROCESSING", result);
    }
}
