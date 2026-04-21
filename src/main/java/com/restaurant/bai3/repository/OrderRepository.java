package com.restaurant.bai3.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }
}
