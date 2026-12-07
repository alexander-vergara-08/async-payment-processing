# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Superficie de practica — NO resuelvas

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs.

- `src/main/java/infrastructure/adapter/out/sqs/SqsMessageAdapter.java` — La pieza p2 (Implementación de adaptador para SQS, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/in/web/MessageController.java` — La pieza p3 (Exposición de endpoints para manejar mensajes, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/out/sns/SnsNotificationAdapter.java` — La pieza p4 (Implementación de adaptador para SNS, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/in/web/NotificationController.java` — La pieza p5 (Exposición de endpoint para enviar notificaciones, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/application/service/PaymentProcessingService.java` — La pieza p6 (Coordinación de flujo asíncrono entre cola y notificación, fase f4) vive aqui: este archivo es su unico dueno (blueprint v2).
- `src/main/java/infrastructure/adapter/in/web/MessageControllerImpl.java` — absorbida: fuga de la pieza p3

## Mapa de componentes

El repo tiene una carpeta por componente. Cada uno se instala y verifica dentro de la suya.

| Componente | Carpeta | Rol | Capa | Track | Tecnologias |
|---|---|---|---|---|---|
| `app` | (raiz) | practice, chapter | server | Java | Amazon SQS, Amazon SNS |
| `infra-local` | (raiz) | support | infra | Compose local | Amazon SQS, Amazon SNS |

## Orden de arranque

1. `docker compose up -d` (en la raiz) — levanta la infraestructura local.
2. `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` — componente `app` (practice, chapter).

### Contratos entre componentes

- `app` expone http (api: http://localhost:8080):
  - `POST /api/messages/enqueue`
  - `GET /api/messages/dequeue`
  - `POST /api/notifications/send`

## Lo que le falta a este proyecto

Esto NO lo tenes que adivinar: salio de comparar el proyecto contra la arquitectura declarada del reto y de un analisis estatico del codigo. Completalo TODO.

### Imports sin uso — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos:

- `src/main/java/application/service/PaymentProcessingService.java` — `PaymentMessage`
- `src/main/java/application/service/PaymentProcessingService.java` — `PaymentNotification`

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2

### Brecha de conocimiento
CONSTRUYE sistemas asíncronos por medio de código y/o uso de componentes de un sistema distribuido. Expone ventajas, desventajas y características en contraste con soluciones síncronas.

### Reto
- Tema: Sistemas asíncronos
- Seniority: advanced-l2
- Tipo: practical
- Título: Diseño y construcción de un sistema asincrónico
- Tiempo estimado: 10 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Exploración y diseño inicial — objetivo: Comprender las ventajas y desventajas de los sistemas asíncronos en contraste con los síncronos y diseñar la arquitectura básica del sistema. — entregable (NO resolver): Documento de diseño que describe la arquitectura del sistema asincrónico, incluyendo los componentes clave y sus responsabilidades, y una pieza de código que define los puertos y modelos necesarios para la comunicación asíncrona.
- Fase 2: Implementación de la cola de mensajes — objetivo: Implementar la cola de mensajes utilizando AWS SQS y asegurar que los mensajes se encolen y desencolen correctamente. — entregable (NO resolver): Código que implementa la cola de mensajes en AWS SQS y permite encolar y desencolar mensajes.
- Fase 3: Implementación del servicio de notificación — objetivo: Implementar un servicio de notificación utilizando AWS SNS para notificar a los usuarios sobre el estado de sus pagos. — entregable (NO resolver): Código que implementa el servicio de notificación en AWS SNS y permite enviar notificaciones a los usuarios.
- Fase 4: Integración y pruebas — objetivo: Integrar los componentes del sistema y realizar pruebas para garantizar que el sistema funcione correctamente. — entregable (NO resolver): Sistema integrado y pruebas que demuestran que el sistema funciona correctamente.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>com.fasterxml.jackson.core</groupId>
            <artifactId>jackson-databind</artifactId>
        </dependency>
        <dependency>
            <groupId>jakarta.validation</groupId>
            <artifactId>jakarta.validation-api</artifactId>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-actuator</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>sns</artifactId>
            <version>2.60.0</version>
        </dependency>
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>sqs</artifactId>
            <version>2.60.0</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/application/port/out/AsyncMessagePort.java ===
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

// === ARCHIVO: src/main/java/domain/PaymentMessage.java ===
package domain;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record PaymentMessage(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    Double amount,

    @NotBlank(message = "User ID cannot be blank")
    String userId,

    @NotBlank(message = "Status cannot be blank")
    String status
) {
    public PaymentMessage {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        Objects.requireNonNull(status, "Status cannot be null");
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public Payment toPayment() {
        return new Payment(transactionId, amount, userId, status);
    }

    public static PaymentMessage fromPayment(Payment payment) {
        return new PaymentMessage(
            payment.id(),
            payment.amount(),
            payment.userId(),
            payment.status()
        );
    }
}

// === ARCHIVO: src/main/java/domain/PaymentNotification.java ===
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

// === ARCHIVO: src/main/java/domain/Payment.java ===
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

// === ARCHIVO: src/main/java/application/port/in/EnqueueRequest.java ===
package application.port.in;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.Objects;

public record EnqueueRequest(
    @NotBlank(message = "Transaction ID cannot be blank")
    String transactionId,

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be positive")
    Double amount,

    @NotBlank(message = "User ID cannot be blank")
    String userId
) {
    public EnqueueRequest {
        Objects.requireNonNull(transactionId, "Transaction ID cannot be null");
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(userId, "User ID cannot be null");
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
    }

    public domain.PaymentMessage toPaymentMessage() {
        return new domain.PaymentMessage(
            transactionId,
            amount,
            userId,
            "PENDING"
        );
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapter/out/sqs/SqsMessageAdapter.java ===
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

// === ARCHIVO: src/main/java/infrastructure/adapter/in/web/MessageController.java ===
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

// === ARCHIVO: src/main/java/infrastructure/adapter/out/sns/SnsNotificationAdapter.java ===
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

// === ARCHIVO: src/main/java/infrastructure/adapter/in/web/NotificationController.java ===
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

// === ARCHIVO: src/main/java/application/service/PaymentProcessingService.java ===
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

// === ARCHIVO: src/main/java/application/port/in/NotificationRequest.java ===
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

// === ARCHIVO: src/main/java/infrastructure/config/AwsConfig.java ===
package infrastructure.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sqs.SqsClient;

import java.net.URI;

@Configuration
public class AwsConfig {

    @Value("${AWS_REGION:us-east-1}")
    private String awsRegion;

    @Value("${AWS_ACCESS_KEY_ID:}")
    private String accessKeyId;

    @Value("${AWS_SECRET_ACCESS_KEY:}")
    private String secretAccessKey;

    @Value("${AWS_SQS_ENDPOINT:}")
    private String sqsEndpoint;

    @Value("${AWS_SNS_ENDPOINT:}")
    private String snsEndpoint;

    @Bean
    public SqsClient sqsClient() {
        var builder = SqsClient.builder()
                .region(Region.of(awsRegion));

        if (!accessKeyId.isBlank() && !secretAccessKey.isBlank()) {
            builder.credentialsProvider(StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(accessKeyId, secretAccessKey)
            ));
        } else {
            builder.credentialsProvider(DefaultCredentialsProvider.create());
        }

        if (!sqsEndpoint.isBlank()) {
            builder.endpointOverride(URI.create(sqsEndpoint));
        }

        return builder.build();
    }

    @Bean
    public SnsClient snsClient() {
        var builder = SnsClient.builder()
                .region(Region.of(awsRegion));

        if (!accessKeyId.isBlank() && !secretAccessKey.isBlank()) {
            builder.credentialsProvider(StaticCredentialsProvider.create(
                    AwsBasicCredentials.create(accessKeyId, secretAccessKey)
            ));
        } else {
            builder.credentialsProvider(DefaultCredentialsProvider.create());
        }

        if (!snsEndpoint.isBlank()) {
            builder.endpointOverride(URI.create(snsEndpoint));
        }

        return builder.build();
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapter/in/web/MessageControllerImpl.java ===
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

// === ARCHIVO: src/main/java/application.yml ===
server:
  port: ${SERVER_PORT:8080}

spring:
  application:
    name: ${APP_NAME:payment-processing-service}
  jackson:
    serialization:
      write-dates-as-timestamps: false
    deserialization:
      fail-on-unknown-properties: false

aws:
  region: ${AWS_REGION:us-east-1}
  sqs:
    queue-name: ${SQS_QUEUE_NAME:payment-queue}
    queue-url: ${SQS_QUEUE_URL:}
  sns:
    topic-arn: ${SNS_TOPIC_ARN:}
  credentials:
    access-key-id: ${AWS_ACCESS_KEY_ID:}
    secret-access-key: ${AWS_SECRET_ACCESS_KEY:}

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when_authorized
  health:
    defaults:
      enabled: true

logging:
  level:
    root: INFO
    com.example: DEBUG
    software.amazon.awssdk: WARN
    org.springframework.web: INFO
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.reto")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}

// === ARCHIVO: docker-compose.yml ===
# Infraestructura local del reto. SOLO desarrollo: credenciales de ejemplo (local-dev-only), puertos en loopback.
# Levantar: docker compose up -d --wait
name: infra-local
services:
  localstack:
    image: "localstack/localstack:3.8.1"
    ports:
      - "127.0.0.1:4566:4566"
    environment:
      SERVICES: "sqs,sns,s3"
    healthcheck:
      test: ["CMD-SHELL","curl -sf http://localhost:4566/_localstack/health > /dev/null || exit 1"]
      interval: 10s
      timeout: 5s
      retries: 12
      start_period: 15s


// === ARCHIVO: infra-local/README.md ===
# Infraestructura local

Servicios de soporte para el reto, definidos en `docker-compose.yml` (raiz del repo).

```bash
docker compose up -d --wait
```

| Servicio | Imagen | Puertos (host) |
|---|---|---|
| LocalStack (SQS, SNS, S3) | `localstack/localstack:3.8.1` | 4566 |

Credenciales: solo de desarrollo local (`local-dev-only`, `local`). No son secretos ni deben reutilizarse.
Los scripts de `infra-local/` (tablas, topics) se ejecutan con el compose en estado healthy.

```
