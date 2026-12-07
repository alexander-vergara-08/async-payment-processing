// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter.out.sns;

import domain.PaymentNotification;
import infrastructure.config.AwsConfig;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class SnsNotificationAdapter {

    private static final Logger log = LoggerFactory.getLogger(SnsNotificationAdapter.class);
    private static final String TOPIC_ARN = System.getenv("AWS_SNS_TOPIC_ARN");

    private final SnsClient snsClient;
    private String topicArn;

    public SnsNotificationAdapter(AwsConfig awsConfig) {
        this.snsClient = awsConfig.snsClient();
    }

    @PostConstruct
    public void init() {
        this.topicArn = Optional.ofNullable(TOPIC_ARN)
                .orElseThrow(() -> new SnsConfigurationException("AWS_SNS_TOPIC_ARN environment variable not set"));
    }

    public void publish(PaymentNotification notification) {
      throw new UnsupportedOperationException("TODO(reto): publish");
    }

    private String buildMessage(PaymentNotification notification) {
      throw new UnsupportedOperationException("TODO(reto): buildMessage");
    }

    public static class SnsOperationException extends RuntimeException {
        public SnsOperationException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static class SnsConfigurationException extends RuntimeException {
        public SnsConfigurationException(String message) {
            super(message);
        }
    }
}