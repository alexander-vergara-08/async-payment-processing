package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record PaymentMessage(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    Double amount,

    @NotBlank(message = "User ID cannot be blank")
    String userId,

    @NotBlank(message = "Status cannot be blank")
    String status
) {
    public PaymentMessage {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public Payment toPayment() {
        return new Payment(transactionId, amount, userId, status);
    }

    public static PaymentMessage fromPayment(Payment payment) {
        return new PaymentMessage(
            payment.id(),
            payment.amount(),
            payment.userId(),
            payment.status()
        );
    }
}