// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter.in.web;

import application.port.in.NotificationRequest;
import domain.PaymentNotification;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import infrastructure.adapter.out.sns.SnsNotificationAdapter;

import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private static final Logger log = LoggerFactory.getLogger(NotificationController.class);

    private final SnsNotificationAdapter snsNotificationAdapter;

    @Inject
    public NotificationController(SnsNotificationAdapter snsNotificationAdapter) {
        this.snsNotificationAdapter = snsNotificationAdapter;
    }

    @PostMapping("/send")
    public ResponseEntity<PaymentNotification> sendNotification(@Valid @RequestBody NotificationRequest request) {
      throw new UnsupportedOperationException("TODO(reto): PostMapping");
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            org.springframework.web.bind.MethodArgumentNotValidException ex) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }
}