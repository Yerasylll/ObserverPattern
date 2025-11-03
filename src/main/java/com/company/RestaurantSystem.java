package com.company;

import com.company.concreteObservers.Customer;
import com.company.concreteObservers.DeliveryService;
import com.company.concreteObservers.Kitchen;
import com.company.concreteObservers.RestaurantManager;
import com.company.concreteSubject.Order;
import com.company.concreteSubject.OrderStatus;

import java.util.Arrays;

public class RestaurantSystem {

    public static void main(String[] args) {
        System.out.println("RESTAURANT ORDER MANAGEMENT SYSTEM");

        Kitchen kitchen = new Kitchen("Bekzat");
        Kitchen kitchen2 = new Kitchen("Aldar");
        DeliveryService delivery = new DeliveryService();
        delivery.setDriverName("Bireu");
        RestaurantManager manager = new RestaurantManager("Qairat");

        Customer customer1 = new Customer("Yerassyl Alimbek", "+7 777 777 77 77");

        System.out.println(" Creating order #1\n");

        Order order1 = new Order(1001, customer1.getName(),
                Arrays.asList("Margherita Pizza", "Caesar Salad", "Coke"));

        order1.attach(customer1);
        order1.attach(kitchen);
        order1.attach(delivery);
        order1.attach(manager);

        System.out.println("\nOrder #1");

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

        order1.detach(customer1);

        System.out.println();

        Customer customer2 = new Customer();
        customer2.setName("Murat Sanzharuly");
        customer2.setPhoneNumber("+7 708 788 88 88");

        Order order2 = new Order();

        order2.setOrderId(1002);
        order2.setCustomerName(customer2.getName());
        order2.setItems(Arrays.asList("Soup", "Besh", "Coke"));

        order2.attach(customer2);
        order2.attach(kitchen2);
        order2.attach(delivery);
        order2.attach(manager);

        try {
            Thread.sleep(1000);
            order2.setStatus(OrderStatus.CONFIRMED);

            Thread.sleep(1000);
            order2.setStatus(OrderStatus.PREPARING);

            Thread.sleep(2000);
            order2.setStatus(OrderStatus.READY);

            Thread.sleep(2000);
            order2.setStatus(OrderStatus.OUT_FOR_DELIVERY);

            Thread.sleep(2000);
            order2.setStatus(OrderStatus.DELIVERED);

            Thread.sleep(2000);
            order2.setStatus(OrderStatus.CANCELLED);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
