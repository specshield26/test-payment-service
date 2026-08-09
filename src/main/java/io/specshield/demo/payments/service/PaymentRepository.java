package io.specshield.demo.payments.service;

import io.specshield.demo.payments.domain.Payment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * In-memory store. A real service would use JPA/Postgres; the storage layer is
 * irrelevant to contract testing, so we keep it trivial and dependency-free
 * to make this demo runnable with nothing but a JDK.
 */
@Repository
public class PaymentRepository {

    private final Map<String, Payment> store = new ConcurrentHashMap<>();

    public Payment save(Payment payment) {
        store.put(payment.getPaymentId(), payment);
        return payment;
    }

    public Optional<Payment> findById(String paymentId) {
        return Optional.ofNullable(store.get(paymentId));
    }

    public List<Payment> findAll(String customerId) {
        List<Payment> all = new ArrayList<>(store.values());
        if (customerId == null || customerId.isBlank()) {
            return all;
        }
        return all.stream()
                .filter(p -> customerId.equals(p.getCustomerId()))
                .toList();
    }
}
