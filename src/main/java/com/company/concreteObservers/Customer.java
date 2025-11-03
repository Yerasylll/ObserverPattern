package com.company.concreteObservers;

import com.company.concreteSubject.Order;
import com.company.observer.Observer;

public class Customer implements Observer {
    private String name;
    private String phoneNumber;

    public Customer(String name, String phoneNumber) {
        this.name = name;
        this.phoneNumber = phoneNumber;
    }

    public Customer() {
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(Order order) {
        System.out.println("[CUSTOMER NOTIFICATION]");
        System.out.println("Hi " + name + "! Your order #" + order.getOrderId() +
                " is now: " + order.getStatus());

        // different messages based on status
        switch (order.getStatus()) {
            case CONFIRMED:
                System.out.println("Your order has been confirmed and will be prepared shortly.");
                break;
            case PREPARING:
                System.out.println("Our chef is preparing your delicious meal!");
                break;
            case READY:
                System.out.println("Your order is ready for pickup!");
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("Your order is on the way! Expected delivery in 20-30 minutes.");
                break;
            case DELIVERED:
                System.out.println("Your order has been delivered. Enjoy your meal!");
                break;
            case CANCELLED:
                System.out.println("Your order has been cancelled. Please contact us for refund.");
                break;
        }
        System.out.println("SMS sent to: " + phoneNumber);
        System.out.println();
    }
    public String getName() {
        return name;
    }
}
