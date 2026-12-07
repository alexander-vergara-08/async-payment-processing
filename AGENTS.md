# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Diseño y construcción de un sistema asincrónico**.

| | |
|---|---|
| Tema | Sistemas asíncronos |
| Nivel | advanced-l2 |
| Chapter | Backend |
| Especialidad | Java |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | hexagonal/clean |
| Tiempo estimado | 10 horas |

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

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml en src/main/resources`
- `capa de dominio con entidades y puertos`
- `capa de aplicacion con casos de uso`
- `capa de infraestructura con adaptadores y @RestController`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos: la del parent (ej. `3.5.6`) y la de cada dependencia que la lleve (ej. Resilience4j `2.2.0`). `3.4` y `2.0` no existen como artefacto y el build muere resolviendo dependencias.
- Las dependencias que el parent POM gestiona van SIN `<version>`: `spring-boot-starter-web`, `-data-jpa`, `-validation`, `-test`, etc.
- Resilience4j publica un artefacto por linea de Spring Boot. Con Spring Boot 3 va `resilience4j-spring-boot3` con version de tres segmentos (ej. `2.2.0`, no `2.0`). `resilience4j-spring-boot2` es de Spring Boot 2 y rompe el arranque.
- Si usas anotaciones de validacion (`@NotNull`, `@Size`, `@Positive`) declara `spring-boot-starter-validation`: el starter web no las trae.
- El `spring-boot-maven-plugin` tiene que estar en `<build><plugins>` o no se empaqueta ejecutable.
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.
- Cada archivo empieza con su `package` y con un `import` por cada clase del proyecto que viva en otro paquete. Usar `PaymentService` desde `infrastructure` sin `import com.x.application.PaymentService` no compila.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- com.fasterxml.jackson.core:jackson-databind
- jakarta.validation:jakarta.validation-api
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter-actuator
- org.springframework.boot:spring-boot-starter-validation
- software.amazon.awssdk:sns 2.60.0
- software.amazon.awssdk:sqs 2.60.0

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Segui el orden de arranque del mapa de componentes (infraestructura local primero) y corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` desde la raiz: mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Exploración y diseño inicial**: Documento de diseño que describe la arquitectura del sistema asincrónico, incluyendo los componentes clave y sus responsabilidades, y una pieza de código que define los puertos y modelos necesarios para la comunicación asíncrona.
- **Fase 2 — Implementación de la cola de mensajes**: Código que implementa la cola de mensajes en AWS SQS y permite encolar y desencolar mensajes.
- **Fase 3 — Implementación del servicio de notificación**: Código que implementa el servicio de notificación en AWS SNS y permite enviar notificaciones a los usuarios.
- **Fase 4 — Integración y pruebas**: Sistema integrado y pruebas que demuestran que el sistema funciona correctamente.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Superficie de practica (NO completes)

Estos archivos SON el ejercicio de la persona. No los implementes; deja stubs. No toques la logica que el reto pide completar.

- [ ] `src/main/java/infrastructure/adapter/out/sqs/SqsMessageAdapter.java` — La pieza p2 (Implementación de adaptador para SQS, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/in/web/MessageController.java` — La pieza p3 (Exposición de endpoints para manejar mensajes, fase f2) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/out/sns/SnsNotificationAdapter.java` — La pieza p4 (Implementación de adaptador para SNS, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/in/web/NotificationController.java` — La pieza p5 (Exposición de endpoint para enviar notificaciones, fase f3) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/application/service/PaymentProcessingService.java` — La pieza p6 (Coordinación de flujo asíncrono entre cola y notificación, fase f4) vive aqui: este archivo es su unico dueno (blueprint v2).
- [ ] `src/main/java/infrastructure/adapter/in/web/MessageControllerImpl.java` — absorbida: fuga de la pieza p3

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Exploración y diseño inicial | Definición de puertos para comunicación asíncrona | — | El documento de diseño incluye una comparación clara entre sistemas síncronos y asíncronos.; El código define puertos y modelos para la comunicación asíncrona con SQS y SNS.; El documento describe cómo SQS y SNS se integrarán en el sistema. | — | — |
| f2 — Implementación de la cola de mensajes | Implementación de adaptador para SQS | `src/main/java/infrastructure/adapter/out/sqs/SqsMessageAdapter.java:SqsMessageAdapter` | El sistema permite encolar mensajes en SQS.; El sistema permite desencolar mensajes de SQS.; Los mensajes desencolados son procesados correctamente.; Se manejan errores al encolar/desencolar mensajes. | — | — |
| f2 — Implementación de la cola de mensajes | Exposición de endpoints para manejar mensajes | `src/main/java/infrastructure/adapter/in/web/MessageController.java:MessageController` | El sistema permite encolar mensajes en SQS.; El sistema permite desencolar mensajes de SQS.; Los mensajes desencolados son procesados correctamente.; Se manejan errores al encolar/desencolar mensajes. | — | — |
| f3 — Implementación del servicio de notificación | Implementación de adaptador para SNS | `src/main/java/infrastructure/adapter/out/sns/SnsNotificationAdapter.java:SnsNotificationAdapter` | El sistema permite enviar notificaciones a través de SNS.; Las notificaciones incluyen información relevante sobre el estado del pago.; Se manejan errores al enviar notificaciones. | — | — |
| f3 — Implementación del servicio de notificación | Exposición de endpoint para enviar notificaciones | `src/main/java/infrastructure/adapter/in/web/NotificationController.java:NotificationController` | El sistema permite enviar notificaciones a través de SNS.; Las notificaciones incluyen información relevante sobre el estado del pago.; Se manejan errores al enviar notificaciones. | — | — |
| f4 — Integración y pruebas | Coordinación de flujo asíncrono entre cola y notificación | `src/main/java/application/service/PaymentProcessingService.java:PaymentProcessingService` | El sistema integra correctamente SQS y SNS.; El caso de uso coordina el encolado de mensajes y el envío de notificaciones.; Se prueban escenarios de error en la integración. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| sin experiencia construyendo soluciones asíncronas. | chequeo estatico (code): exige `async`, `asynchronous`, `SQS`, `SNS`; prohibe `sync`, `synchronous` | Restriccion no verificada en chequeo estatico (code): exige `async`, `asynchronous`, `SQS`, `SNS`; prohibe `sync`, `synchronous` |

## Lo que falta y tenes que completar

### Imports sin uso (2) — no rompen la compilacion

Limpieza opcional: el proyecto compila igual con ellos.

- `src/main/java/application/service/PaymentProcessingService.java` — `PaymentMessage`
- `src/main/java/application/service/PaymentProcessingService.java` — `PaymentNotification`

### Presentes (18)

- `pom.xml`
- `src/main/java/application/port/out/AsyncMessagePort.java`
- `src/main/java/domain/PaymentMessage.java`
- `src/main/java/domain/PaymentNotification.java`
- `src/main/java/domain/Payment.java`
- `src/main/java/application/port/in/EnqueueRequest.java`
- `src/main/java/infrastructure/adapter/out/sqs/SqsMessageAdapter.java`
- `src/main/java/infrastructure/adapter/in/web/MessageController.java`
- `src/main/java/infrastructure/adapter/out/sns/SnsNotificationAdapter.java`
- `src/main/java/infrastructure/adapter/in/web/NotificationController.java`
- `src/main/java/application/service/PaymentProcessingService.java`
- `src/main/java/application/port/in/NotificationRequest.java`
- `src/main/java/infrastructure/config/AwsConfig.java`
- `src/main/java/infrastructure/adapter/in/web/MessageControllerImpl.java`
- `src/main/java/application.yml`
- `src/main/java/Application.java`
- `docker-compose.yml`
- `infra-local/README.md`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/fintech/payment` (ausente)
- `src/main/java/com/fintech/payment/application` (ausente)
- `src/main/java/com/fintech/payment/application/port/in` (ausente)
- `src/main/java/com/fintech/payment/application/port/out` (ausente)
- `src/main/java/com/fintech/payment/application/service` (ausente)
- `src/main/java/com/fintech/payment/domain` (ausente)
- `src/main/java/com/fintech/payment/infrastructure/adapter/in/web` (ausente)
- `src/main/java/com/fintech/payment/infrastructure/adapter/out/sqs` (ausente)
- `src/main/java/com/fintech/payment/infrastructure/adapter/out/sns` (ausente)
- `src/main/java/com/fintech/payment/infrastructure/config` (ausente)
- `src/main/resources` (ausente)
- `src/test/java/com/fintech/payment` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

El comando tiene que pasar SIN implementar los archivos de la superficie de practica: solo andamiaje.

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- Cada componente vive en su carpeta: instala y compila dentro de ella, y no muevas archivos entre componentes.
- Respeta los contratos entre componentes (endpoints, topics) tal como estan declarados en el mapa de componentes.
- El patron es **hexagonal/clean**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Backend, Especialidad Desarrollador, Tecnología Java, Advanced L2
- Brecha que el reto ataca: CONSTRUYE sistemas asíncronos por medio de código y/o uso de componentes de un sistema distribuido. Expone ventajas, desventajas y características en contraste con soluciones síncronas.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
