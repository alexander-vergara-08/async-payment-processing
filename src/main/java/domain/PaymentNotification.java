package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;

public record PaymentNotification(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotBlank(message = "User ID cannot be blank")
    String userId,

    @NotBlank(message = "Message cannot be blank")
    String message,

    @NotBlank(message = "Status cannot be blank")
    String status
) {
    public PaymentNotification {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(message, "Message cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
    }

    public Payment toPayment() {
        return new Payment(transactionId, null, userId, status);
    }

    public static PaymentNotification fromPayment(Payment payment, String message) {
        return new PaymentNotification(
            payment.id(),
            payment.userId(),
            message,
            payment.status()
        );
    }
}