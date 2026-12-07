package application.port.out;

import domain.PaymentMessage;
import java.util.concurrent.CompletableFuture;

/**
 * Asynchronous message port for SQS/SNS integration.
 * Provides async operations for enqueueing and dequeueing payment messages.
 */
public interface AsyncMessagePort {
    /**
     * Asynchronously enqueues a payment message to SQS.
     * @param message the payment message to enqueue
     * @return a CompletableFuture containing the enqueued message
     */
    CompletableFuture<PaymentMessage> enqueueMessage(PaymentMessage message);
    
    /**
     * Asynchronously dequeues a payment message from SQS.
     * @return a CompletableFuture containing the dequeued message, or null if empty
     */
    CompletableFuture<PaymentMessage> dequeueMessage();
}