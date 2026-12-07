// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter.out.sqs;

import application.port.out.AsyncMessagePort;
import domain.PaymentMessage;
import infrastructure.config.AwsConfig;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@ApplicationScoped
public class SqsMessageAdapter implements AsyncMessagePort {

    private static final Logger log = LoggerFactory.getLogger(SqsMessageAdapter.class);
    private static final String QUEUE_NAME = System.getenv("AWS_SQS_QUEUE_NAME");
    private static final String QUEUE_URL = System.getenv("AWS_SQS_QUEUE_URL");

    private final SqsClient sqsClient;
    private String queueUrl;

    @Inject
    public SqsMessageAdapter(AwsConfig awsConfig) {
        this.sqsClient = awsConfig.sqsClient();
    }

    @PostConstruct
    public void init() {
        this.queueUrl = Optional.ofNullable(QUEUE_URL)
                .orElseGet(() -> {
                    try {
                        return sqsClient.getQueueUrl(GetQueueUrlRequest.builder()
                                .queueName(QUEUE_NAME)
                                .build())
                                .queueUrl();
                    } catch (QueueDoesNotExistException e) {
                        log.error("Queue {} does not exist", QUEUE_NAME);
                        throw new SqsQueueNotFoundException("Queue not found: " + QUEUE_NAME, e);
                    }
                });
    }

    @Override
    public PaymentMessage enqueueMessage(PaymentMessage message) {
      throw new UnsupportedOperationException("TODO(reto): enqueueMessage");
    }

    @Override
    public PaymentMessage dequeueMessage() {
      throw new UnsupportedOperationException("TODO(reto): dequeueMessage");
    }

    private String toJson(PaymentMessage message) {
      throw new UnsupportedOperationException("TODO(reto): toJson");
    }

    private PaymentMessage fromJson(String json) {
      throw new UnsupportedOperationException("TODO(reto): fromJson");
    }

    public static class SqsOperationException extends RuntimeException {
        public SqsOperationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static class SqsQueueNotFoundException extends RuntimeException {
        public SqsQueueNotFoundException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}