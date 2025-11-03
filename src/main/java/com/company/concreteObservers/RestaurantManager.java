package com.company.concreteObservers;

import com.company.concreteSubject.Order;
import com.company.observer.Observer;

public class RestaurantManager implements Observer {
    private String managerName;
    private int totalOrders;
    private int completedOrders;
    private int cancelledOrders;

    public RestaurantManager(String managerName) {
        this.managerName = managerName;
        this.totalOrders = 0;
        this.completedOrders = 0;
        this.cancelledOrders = 0;
    }

    @Override
    public void update(Order order) {
        System.out.println("[MANAGER DASHBOARD]");
        System.out.println("Manager " + managerName + " - Order #" + order.getOrderId() +
                " status: " + order.getStatus());

        switch(order.getStatus()) {
            case PLACED:
                totalOrders++;
                System.out.println("Order Placed");
                break;
            case DELIVERED:
                completedOrders++;
                System.out.println("Order completed successfully");
                break;
            case CANCELLED:
                cancelledOrders++;
                System.out.println("Order cancelled successfully");
                break;
            default:
                System.out.println("Order progressing normally");
        }

        System.out.println("Statistics - Total: " + totalOrders +
                ", Completed: " + completedOrders +
                ", Cancelled: " + cancelledOrders);
        System.out.println();
    }

}
