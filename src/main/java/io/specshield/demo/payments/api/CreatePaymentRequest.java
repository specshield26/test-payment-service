package io.specshield.demo.payments.api;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * Request body for POST /payments.
 *
 * <p>Fields marked {@code @NotNull}/{@code @NotBlank} here are the same fields
 * listed under {@code required:} in openapi.yaml. Keep them in sync — SpecShield
 * reads the spec, so if you add a required field here but not there, consumers
 * will not be warned until it breaks in production.
 */
public record CreatePaymentRequest(

        @NotNull @DecimalMin("0.01")
        BigDecimal amount,

        @NotBlank
        String currency,

        @NotBlank
        String customerId,

        String method,

        String idempotencyKey
) {}
