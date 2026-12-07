# Diseño y construcción de un sistema asincrónico

El sistema de procesamiento de pagos de una fintech necesita ser actualizado para manejar un volumen creciente de transacciones. Actualmente, el sistema funciona de manera síncrona, lo que está causando latencias y tiempos de respuesta altos durante picos de carga. Se requiere construir un sistema asincrónico utilizando AWS SQS y AWS SNS para mejorar la eficiencia y escalabilidad. El sistema debe ser capaz de manejar transacciones de manera asíncrona, notificar a los usuarios sobre el estado de sus pagos y garantizar la entrega de mensajes incluso en caso de fallos temporales.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Sistemas asíncronos |
| **Nivel** | advanced-l2 |
| **Tipo** | practical |
| **Tiempo estimado** | 10 horas |

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y verificar que compila y arranca antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y compila ejecutando `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q` en la raíz del repositorio.
- Confirma que el comando termina sin errores: el proyecto arranca y sus pruebas corren.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** El proyecto compila/arranca sin errores con `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q`.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando de verificación falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando de verificación y las reglas del repositorio.

</details>

### Fase 1: Exploración y diseño inicial

**Objetivo:** Comprender las ventajas y desventajas de los sistemas asíncronos en contraste con los síncronos y diseñar la arquitectura básica del sistema.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- El documento debe incluir una comparación entre sistemas síncronos y asíncronos, destacando ventajas y desventajas.
- Definir los puertos y modelos en el componente `app` que serán utilizados para la comunicación asíncrona con SQS y SNS.
- Asegurar que el documento y el código reflejen la decisión de usar SQS para colas y SNS para notificaciones.

**Entregable:** Documento de diseño que describe la arquitectura del sistema asincrónico, incluyendo los componentes clave y sus responsabilidades, y una pieza de código que define los puertos y modelos necesarios para la comunicación asíncrona.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo los sistemas asíncronos pueden mejorar la escalabilidad y la eficiencia en comparación con los sistemas síncronos.
- Piensa en cómo manejarías la persistencia y el procesamiento de mensajes en un sistema asíncrono.

</details>

### Fase 2: Implementación de la cola de mensajes

**Objetivo:** Implementar la cola de mensajes utilizando AWS SQS y asegurar que los mensajes se encolen y desencolen correctamente.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Configura una cola de mensajes en AWS SQS para encolar las transacciones de pago.
- Implementa la lógica para encolar los mensajes en la cola y desencolarlos para su procesamiento.

**Entregable:** Código que implementa la cola de mensajes en AWS SQS y permite encolar y desencolar mensajes.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejarías los errores de encolamiento y desencolamiento de mensajes.
- Piensa en cómo garantizarías que los mensajes se procesen en el orden correcto.

</details>

### Fase 3: Implementación del servicio de notificación

**Objetivo:** Implementar un servicio de notificación utilizando AWS SNS para notificar a los usuarios sobre el estado de sus pagos.

**Tiempo estimado:** 3 horas

**Instrucciones:**

- Configura un tema de notificación en AWS SNS para enviar notificaciones a los usuarios.
- Implementa la lógica para publicar mensajes en el tema de notificación y enviar notificaciones a los usuarios.

**Entregable:** Código que implementa el servicio de notificación en AWS SNS y permite enviar notificaciones a los usuarios.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo manejarías los errores de publicación de mensajes en AWS SNS.
- Piensa en cómo garantizarías que las notificaciones se envíen de manera confiable.

</details>

### Fase 4: Integración y pruebas

**Objetivo:** Integrar los componentes del sistema y realizar pruebas para garantizar que el sistema funcione correctamente.

**Tiempo estimado:** 2 horas

**Instrucciones:**

- Integra la cola de mensajes y el servicio de notificación en el sistema de procesamiento de pagos.
- Realiza pruebas para garantizar que los mensajes se encolen y desencolen correctamente y que las notificaciones se envíen de manera confiable.

**Entregable:** Sistema integrado y pruebas que demuestran que el sistema funciona correctamente.

<details>
<summary>Pistas de conocimiento</summary>

- Considera cómo probarías la integración de los componentes del sistema.
- Piensa en cómo garantizarías que el sistema funcione correctamente en diferentes escenarios de carga y fallos.

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es un sistema asíncrono y cómo difiere de un sistema síncrono?
- **paraQueSirve**: ¿Para qué sirve un sistema asíncrono en el contexto de procesamiento de pagos?
- **comoSeUsa**: ¿Cómo se usa AWS SQS y AWS SNS para construir un sistema asíncrono?
- **erroresComunes**: ¿Cuáles son los errores comunes al construir un sistema asíncrono y cómo se pueden mitigar?
- **queDecisionesImplica**: ¿Qué decisiones implica la construcción de un sistema asíncrono y cómo se pueden justificar?

## Criterios de Evaluacion

- Comprensión de las ventajas y desventajas de los sistemas asíncronos.
- Diseño de la arquitectura básica del sistema utilizando AWS SQS y AWS SNS.
- Implementación de la cola de mensajes en AWS SQS.
- Implementación del servicio de notificación en AWS SNS.
- Integración y pruebas del sistema integrado.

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

## Pruebas de aceptacion

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

## Restricciones del pedido

| Restriccion | Donde se cumple | Estado |
|-------------|-----------------|--------|
| sin experiencia construyendo soluciones asíncronas. | chequeo estatico (code): exige `async`, `asynchronous`, `SQS`, `SNS`; prohibe `sync`, `synchronous` | Restriccion no verificada en chequeo estatico (code): exige `async`, `asynchronous`, `SQS`, `SNS`; prohibe `sync`, `synchronous` |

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

## Verificacion

El proyecto esta listo para trabajar cuando este comando corre sin errores:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package && docker compose config -q
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*
