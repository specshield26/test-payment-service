package io.specshield.demo.payments.api;

import io.specshield.demo.payments.domain.Payment;

import java.math.BigDecimal;

/**
 * Response body returned for every payment endpoint.
 *
 * <p>THIS is what consumers depend on. Every field below appears in
 * openapi.yaml under {@code components.schemas.Payment}. Removing one,
 * renaming one, or changing its type is a breaking change for anyone
 * who reads it — which is precisely what SpecShield detects.
 */
public record PaymentResponse(
        String paymentId,
        BigDecimal amount,
        String currency,
        String status,
        String customerId,
        String method,
        String receiptUrl,
        String createdAt
) {
    public static PaymentResponse from(Payment p) {
        return new PaymentResponse(
                p.getPaymentId(),
                p.getAmount(),
                p.getCurrency(),
                p.getStatus().name(),
                p.getCustomerId(),
                p.getMethod(),
                p.getReceiptUrl(),
                p.getCreatedAt().toString()
        );
    }
}
