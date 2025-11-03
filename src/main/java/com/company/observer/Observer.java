package com.company.observer;

import com.company.concreteSubject.Order;

public interface Observer {
    void update(Order order);
}
