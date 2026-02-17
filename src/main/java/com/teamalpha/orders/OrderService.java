package com.teamalpha.orders;

public class OrderService {

    public String createOrder(String customerId, String product) {
        return "Order created for " + customerId + ": " + product;
    }

    public String getOrderStatus(String orderId) {
        return "Order " + orderId + " is PROCESSING";
    }

    public static void main(String[] args) {
        OrderService service = new OrderService();
        System.out.println(service.createOrder("C-1001", "Checking Account"));
        System.out.println(service.getOrderStatus("ORD-5001"));
    }
}
