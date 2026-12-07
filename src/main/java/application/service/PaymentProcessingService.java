// TODO(reto): archivo stubbeado; implementa los cuerpos.
package application.service;

import application.port.out.AsyncMessagePort;
import domain.Payment;
import domain.PaymentMessage;
import domain.PaymentNotification;
import infrastructure.adapter.out.sns.SnsNotificationAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentProcessingService {

    private static final Logger log = LoggerFactory.getLogger(PaymentProcessingService.class);

    private final AsyncMessagePort asyncMessagePort;
    private final SnsNotificationAdapter snsNotificationAdapter;

    public PaymentProcessingService(
            AsyncMessagePort asyncMessagePort,
            SnsNotificationAdapter snsNotificationAdapter) {
        this.asyncMessagePort = asyncMessagePort;
        this.snsNotificationAdapter = snsNotificationAdapter;
    }

    public void processPayment(Payment payment) {
      throw new UnsupportedOperationException("TODO(reto): processPayment");
    }

    public static class PaymentProcessingException extends RuntimeException {
        public PaymentProcessingException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}