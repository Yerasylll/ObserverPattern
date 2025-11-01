package com.company;

import java.util.Arrays;

public class RestaurantSystem {

    public static void main(String[] args) {
        System.out.println("   RESTAURANT ORDER MANAGEMENT SYSTEM");

        // Create observers (components that will be notified)
        Customer customer1 = new Customer("Yerassyl Alimbek", "+7 777 777 77 77");
        Kitchen kitchen = new Kitchen("Bekzat");
        DeliveryService delivery = new DeliveryService("Bireu");
        RestaurantManager manager = new RestaurantManager("Qairat");

        System.out.println(" Creating order #1\n");

        // Create an order (Subject)
        Order order1 = new Order(1001, customer1.getName(),
                Arrays.asList("Margherita Pizza", "Caesar Salad", "Coke"));

        // Attach observers to the order
        order1.attach(customer1);
        order1.attach(kitchen);
        order1.attach(delivery);
        order1.attach(manager);

        System.out.println("\nORDER #1 LIFECYCLE");

        try {
            Thread.sleep(1000);
            order1.setStatus(OrderStatus.CONFIRMED);

            Thread.sleep(1000);
            order1.setStatus(OrderStatus.PREPARING);

            Thread.sleep(2000);
            order1.setStatus(OrderStatus.READY);

            Thread.sleep(1000);
            order1.setStatus(OrderStatus.OUT_FOR_DELIVERY);

            Thread.sleep(2000);
            order1.setStatus(OrderStatus.DELIVERED);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Demonstrate detaching an observer
        order1.detach(customer1);
        System.out.println("Customer will no longer receive notifications for Order #1\n");
    }
}
