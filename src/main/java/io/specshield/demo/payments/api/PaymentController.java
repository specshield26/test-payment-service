package io.specshield.demo.payments.api;

import io.specshield.demo.payments.domain.Payment;
import io.specshield.demo.payments.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * The public HTTP surface of this service.
 *
 * <p>Every route and every response field here is mirrored in {@code openapi.yaml}.
 * That file is what gets published to SpecShield on each build:
 *
 * <pre>
 *   specshield bdct publish-provider --provider payment-service --spec openapi.yaml
 * </pre>
 */
@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PaymentResponse create(@Valid @RequestBody CreatePaymentRequest request) {
        Payment payment = service.create(request);
        return PaymentResponse.from(payment);
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<?> getById(@PathVariable String paymentId) {
        return service.findById(paymentId)
                .map(p -> ResponseEntity.ok((Object) PaymentResponse.from(p)))
                .orElseGet(() -> ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body(new ErrorResponse("PAYMENT_NOT_FOUND",
                                "No payment with id " + paymentId)));
    }

    @GetMapping
    public List<PaymentResponse> list(@RequestParam(required = false) String customerId) {
        return service.list(customerId).stream()
                .map(PaymentResponse::from)
                .toList();
    }
}
