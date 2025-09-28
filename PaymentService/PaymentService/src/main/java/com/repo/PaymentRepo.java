package com.repo;

import com.model.Payment;
import com.mongodb.MongoCredential;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PaymentRepo extends MongoRepository<Payment, Integer> {
    Payment findByOrderId(Integer orderId);
    // Define any custom query methods if needed
    // For example:
    // List<Payment> findByUserId(String userId);
}
