package application.port.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record EnqueueRequest(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    Double amount,

    @NotBlank(message = "User ID cannot be blank")
    String userId
) {
    public EnqueueRequest {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public domain.PaymentMessage toPaymentMessage() {
        return new domain.PaymentMessage(
            transactionId,
            amount,
            userId,
            "PENDING"
        );
    }
}