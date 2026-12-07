package application.port.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.Objects;

public record NotificationRequest(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotBlank(message = "User ID cannot be blank")
    String userId,

    @NotBlank(message = "Message cannot be blank")
    String message
) {
    public NotificationRequest {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(message, "Message cannot be null");
    }

    public domain.PaymentNotification toPaymentNotification(String status) {
        return new domain.PaymentNotification(
            transactionId,
            userId,
            message,
            status
        );
    }
}