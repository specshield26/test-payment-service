package io.specshield.demo.payments;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Payments provider service.
 *
 * <p>This is the "provider" side of the contract: it publishes an OpenAPI spec
 * ({@code openapi.yaml}) to SpecShield, and other teams' services (consumers)
 * record what they depend on. SpecShield's job is to tell us, before we deploy,
 * whether a change we made to this API would break any of them.
 */
@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }
}
