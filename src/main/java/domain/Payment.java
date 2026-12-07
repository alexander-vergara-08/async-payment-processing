package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record Payment(
    @NotBlank(message = "ID cannot be blank")
    String id,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    Double amount,

    @NotBlank(message = "User ID cannot be blank")
    String userId,

    @NotBlank(message = "Status cannot be blank")
    String status
) {
    public Payment {
        Objects.requireNonNull(id, "ID cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
        if (amount != null && amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public boolean isCompleted() {
        return "COMPLETED".equalsIgnoreCase(status);
    }

    public boolean isFailed() {
        return "FAILED".equalsIgnoreCase(status);
    }
}