package io.specshield.demo.payments.domain;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * A payment as this service stores it.
 *
 * <p>Note the separation from the API layer: this is the internal model.
 * What we expose over HTTP lives in {@code api/PaymentResponse} and is
 * described by {@code openapi.yaml}. Consumers depend on the API shape,
 * not on this class — which is exactly why the spec is the contract.
 */
public class Payment {

    private final String paymentId;
    private final BigDecimal amount;
    private final String currency;
    private final String customerId;
    private final String method;
    private final String receiptUrl;
    private final Instant createdAt;
    private PaymentStatus status;

    public Payment(String paymentId, BigDecimal amount, String currency,
                   String customerId, String method, String receiptUrl,
                   Instant createdAt, PaymentStatus status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.customerId = customerId;
        this.method = method;
        this.receiptUrl = receiptUrl;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getPaymentId()   { return paymentId; }
    public BigDecimal getAmount()  { return amount; }
    public String getCurrency()    { return currency; }
    public String getCustomerId()  { return customerId; }
    public String getMethod()      { return method; }
    public String getReceiptUrl()  { return receiptUrl; }
    public Instant getCreatedAt()  { return createdAt; }
    public PaymentStatus getStatus() { return status; }

    public void markCaptured() { this.status = PaymentStatus.CAPTURED; }
}
