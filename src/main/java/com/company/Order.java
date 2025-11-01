package com.company;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order implements Subject{
    private int orderId;
    private String customerName;
    private List<String> items;
    private OrderStatus status;
    private LocalDateTime orderTime;
    private List<Observer> observers;

    public Order(int orderId, String customerName, List<String> items) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>(items);
        this.status = OrderStatus.PLACED;
        this.orderTime = LocalDateTime.now();
        this.observers = new ArrayList<>();
    }

    @Override
    public void attach(Observer observer) {
        if(!observers.contains(observer)) {
            observers.add(observer);
            System.out.println(observer.getClass().getSimpleName() + " subscribed to Order #" + orderId);
        }
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
        System.out.println(observer.getClass().getSimpleName() + " unsubscribed from Order #" + orderId);
    }

    @Override
    public void notifyObservers() {
        for(Observer observer : observers) {
            observer.update(this);
        }
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        System.out.println("\n--- Order #" + orderId + " status changed to: " + status + " ---");
        notifyObservers();
    }

    // getters
    public int getOrderId() { return orderId; }

    public String getCustomerName() { return customerName; }

    public List<String> getItems() { return new ArrayList<>(items); }

    public OrderStatus getStatus() { return status; }

    public LocalDateTime getOrderTime() { return orderTime; }

    @Override
    public String toString() {
        return "Order #" + orderId + " - Customer: " + customerName +
                ", Status: " + status + ", Items: " + items;
    }
}
