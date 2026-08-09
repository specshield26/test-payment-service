package io.specshield.demo.payments.service;

import io.specshield.demo.payments.api.CreatePaymentRequest;
import io.specshield.demo.payments.domain.Payment;
import io.specshield.demo.payments.domain.PaymentStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final PaymentRepository repository;
    private final AtomicLong sequence = new AtomicLong(1000);

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment create(CreatePaymentRequest request) {
        String id = "PAY-" + sequence.incrementAndGet();
        Payment payment = new Payment(
                id,
                request.amount(),
                request.currency(),
                request.customerId(),
                request.method() == null ? "CARD" : request.method(),
                "https://receipts.example.com/" + id + ".pdf",
                Instant.now(),
                PaymentStatus.AUTHORIZED
        );
        return repository.save(payment);
    }

    public Optional<Payment> findById(String paymentId) {
        return repository.findById(paymentId);
    }

    public List<Payment> list(String customerId) {
        return repository.findAll(customerId);
    }
}
