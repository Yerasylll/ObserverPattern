package com.company.concreteObservers;

import com.company.concreteSubject.Order;
import com.company.observer.Observer;

public class Kitchen implements Observer {
    private String chefName;

    public Kitchen(String chefName) {
        this.chefName = chefName;
    }

    @Override
    public void update(Order order) {
        System.out.println("[KITCHEN NOTIFICATION]");
        System.out.println("Chef " + chefName + " received update for Order #" + order.getOrderId());

        switch(order.getStatus()) {
            case PLACED:
                System.out.println("New order received! Items to prepare:");
                for(String item : order.getItems()) {
                    System.out.println(" - " + item);
                }
                break;
            case CONFIRMED:
                System.out.println("Order confirmed. Adding to preparation queue...");
                break;
            case PREPARING:
                System.out.println("Starting preparation of order...");
                break;
            case READY:
                System.out.println("Order preparation completed. Moving to pickup area.");
                break;
            case CANCELLED:
                System.out.println("Order cancelled. Stopping preparation if started.");
                break;
            default:
                System.out.println("Order status: " + order.getStatus());
        }
        System.out.println();
    }
}
