// TODO(reto): archivo stubbeado; implementa los cuerpos.
package infrastructure.adapter.in.web;

import application.port.in.EnqueueRequest;
import application.port.out.AsyncMessagePort;
import domain.PaymentMessage;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private static final Logger log = LoggerFactory.getLogger(MessageController.class);

    private final AsyncMessagePort asyncMessagePort;

    @Inject
    public MessageController(AsyncMessagePort asyncMessagePort) {
        this.asyncMessagePort = asyncMessagePort;
    }

    @PostMapping("/enqueue")
    public ResponseEntity<PaymentMessage> enqueueMessage(@Valid @RequestBody EnqueueRequest request) {
      throw new UnsupportedOperationException("TODO(reto): PostMapping");
    }

    @GetMapping("/dequeue")
    public ResponseEntity<PaymentMessage> dequeueMessage() {
      throw new UnsupportedOperationException("TODO(reto): GetMapping");
    }

    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(
            org.springframework.web.bind.MethodArgumentNotValidException ex) {
              throw new UnsupportedOperationException("TODO(reto): ExceptionHandler");
            }
}