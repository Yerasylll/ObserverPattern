package com.company.concreteObservers;

import com.company.concreteSubject.Order;
import com.company.observer.Observer;

public class DeliveryService implements Observer {
    private String driverName;
    private boolean isAvailable;

    public DeliveryService() {}

    public DeliveryService(String driverName) {
        this.driverName = driverName;
        this.isAvailable = true;
    }

    @Override
    public void update(Order order) {
        System.out.println("[DELIVERY SERVICE NOTIFICATION]");
        System.out.println("Driver " + driverName + " received update for Order #" + order.getOrderId());

        switch (order.getStatus()) {
            case READY:
                if (isAvailable) {
                    System.out.println("Order is ready! Assigning to driver " + driverName);
                    System.out.println("Driver will pick up from restaurant shortly.");
                } else {
                    System.out.println("Driver currently unavailable. Finding alternative...");
                }
                break;
            case OUT_FOR_DELIVERY:
                System.out.println("Driver " + driverName + " is en route to customer.");
                System.out.println("Estimated delivery time: 20-30 minutes");
                isAvailable = false;
                break;
            case DELIVERED:
                System.out.println("Order successfully delivered by " + driverName);
                System.out.println("Driver is now available for next delivery.");
                isAvailable = true;
                break;
            case CANCELLED:
                System.out.println("Order cancelled. No delivery needed.");
                break;
            default:
                System.out.println("Monitoring order status: " + order.getStatus());
        }
        System.out.println();
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }
}
