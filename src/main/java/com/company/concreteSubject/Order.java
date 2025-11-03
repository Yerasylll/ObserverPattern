package com.company.concreteSubject;

import com.company.observer.Observer;
import com.company.subject.Subject;
import java.util.ArrayList;
import java.util.List;

public class Order implements Subject {
    private int orderId;
    private String customerName;
    private List<String> items;
    private OrderStatus status;
    private final List<Observer> observers = new ArrayList<>();

    public Order() {
    }

    public Order(int orderId, String customerName, List<String> items) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.items = new ArrayList<>(items);
        this.status = OrderStatus.PLACED;

    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setItems(List<String> items) {
        this.items = new ArrayList<>(items);
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
        System.out.println("\n  Order #" + orderId + " status changed to: " + status + " ");
        notifyObservers();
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

    public int getOrderId() { return orderId; }

    public String getCustomerName() { return customerName; }

    public List<String> getItems() { return new ArrayList<>(items); }

    public OrderStatus getStatus() { return status; }


    @Override
    public String toString() {
        return "Order #" + orderId + " - Customer: " + customerName +
                ", Status: " + status + ", Items: " + items;
    }
}
