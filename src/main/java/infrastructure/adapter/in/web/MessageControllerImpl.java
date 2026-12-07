// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter.in.web;

import application.port.in.EnqueueRequest;
import application.port.in.NotificationRequest;
import domain.PaymentMessage;
import domain.PaymentNotification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class MessageControllerImpl {

    private static final Logger log = LoggerFactory.getLogger(MessageControllerImpl.class);

    private final MessageController messageController;
    private final NotificationController notificationController;

    public MessageControllerImpl(MessageController messageController,
                                  NotificationController notificationController) {
        this.messageController = messageController;
        this.notificationController = notificationController;
    }

    @PostMapping("/messages/enqueue")
    public ResponseEntity<PaymentMessage> enqueueMessage(@Valid @RequestBody EnqueueRequest request) {
      throw new UnsupportedOperationException("TODO(reto): PostMapping");
    }

    @GetMapping("/messages/dequeue")
    public ResponseEntity<PaymentMessage> dequeueMessage() {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @PostMapping("/notifications/send")
    public ResponseEntity<PaymentNotification> sendNotification(@Valid @RequestBody NotificationRequest request) {
      throw new UnsupportedOperationException("TODO(reto): PostMapping");
    }
}