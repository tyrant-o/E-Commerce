package com.ojas.razor_pay.repository;

import com.ojas.razor_pay.model.Order;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface OrderRepository extends MongoRepository<Order, String> {
    Optional<Order> findById(String orderId);
    List<Order> findByUserId(String userId);
}
