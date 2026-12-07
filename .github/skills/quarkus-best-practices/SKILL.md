---
name: quarkus-best-practices
description: >-
  Crea proyectos de API REST con Quarkus y aplica una arquitectura en capas
  (controllers, services, repositories y models); también guía cambios en
  entities, repositories, services y controllers de proyectos Quarkus existentes.
---

# Quarkus best practices

Usa este skill cuando el usuario solicite crear una API básica con Quarkus, o
crear, agregar o modificar un entity, repository, service o controller en un
proyecto Quarkus.

## Alcance y reglas de decisión

- Si el usuario pide una API nueva, genera el proyecto; no sustituyas la
  generación oficial por un arquetipo o un proyecto inventado manualmente.
- Si pide cambios en un proyecto existente, inspecciona y conserva sus
  convenciones; no vuelvas a generar ni reestructures toda la aplicación.
- La persistencia es opcional y solo se agrega cuando el usuario la pida
  expresamente (por ejemplo, «agrega Panache con PostgreSQL»). No agregues
  Hibernate ORM, Panache ni el driver de PostgreSQL por defecto, incluso si la
  API solicitada incluye entities o repositories.
- Si el usuario pide persistencia sin indicar tecnología, pregunta qué
  persistencia desea antes de añadir extensiones. Cuando solicite Panache con
  PostgreSQL, añade `quarkus-hibernate-orm-panache` y `quarkus-jdbc-postgresql`
  en ese momento.
- Respeta el alcance pedido: crear o cambiar el skill no significa generar una
  aplicación.

## Creación de un proyecto nuevo

1. Obtén el nombre del directorio raíz del workspace destino y úsalo
   literalmente como `artifactId` y nombre del proyecto. Si no hay workspace
   destino identificable, pregunta antes de generar.
2. Antes de seleccionar la plataforma, consulta la documentación oficial en
   `https://quarkus.io` y las versiones disponibles en
   `https://code.quarkus.io`. Elige una versión estable documentada que sea
   Quarkus `3.40.1` o superior; da preferencia a una versión LTS cuando esté
   disponible. Confirma también en la documentación oficial que esa versión
   soporta Java 25. No asumas que una versión de desarrollo o una versión más
   alta es LTS. Si no puedes verificar una versión que cumpla ambos requisitos,
   explica el bloqueo y pregunta al usuario en vez de seleccionar una versión
   incompatible.
3. Genera el proyecto usando el generador oficial
   [Quarkus Code](https://code.quarkus.io). Configura:
   - Build tool: Maven.
   - Language: Java, versión 25.
   - Platform: la versión verificada en el paso anterior.
   - Group: `com.jmgr.quarkus`.
   - Artifact/project name: nombre del directorio raíz del workspace.
   - Package: `com.jmgr.quarkus.{artifactId}.app`.
   - Packaging: `jar`.
   - Configuration: `application.properties`.
   - Extensiones base: `quarkus-rest-jackson`, `quarkus-arc`,
     `quarkus-hibernate-validator` y `quarkus-smallrye-openapi`.
4. No selecciones dependencias de persistencia en Code Quarkus salvo que el
   usuario haya pedido persistencia. A petición expresa de Panache y
   PostgreSQL, incluye además `quarkus-hibernate-orm-panache` y
   `quarkus-jdbc-postgresql`.
5. Comprueba que el resultado incluye Maven Wrapper. Los scripts
   `mvnw` y `mvnw.cmd` van en la raíz del proyecto; sus archivos de soporte van
   en `.mvn/wrapper/`. No muevas los scripts dentro de `.mvn`.
6. Usa `src/main/java/com/jmgr/quarkus/{artifactId}/app/` como raíz de
   paquetes y crea los paquetes `models`, `controllers`, `services` y
   `repositories`. Añade el paquete `mappers` para los mappers explícitos.
   Crea solo los archivos de ejemplo que sean necesarios para la petición;
   evita generar funcionalidades de negocio no solicitadas.
7. Configura y verifica Quarkus Dev Mode para habilitar live coding, hot reload
   y Dev UI. El comando predeterminado para iniciar localmente es
   `./mvnw quarkus:dev` (en Windows se puede ejecutar
   `.\mvnw.cmd quarkus:dev`). La Dev UI está disponible en modo desarrollo.
8. Verifica el wrapper, la compilación y los tests pertinentes; si el entorno
   permite iniciar la aplicación, comprueba el arranque en Dev Mode. Comunica
   con claridad los comandos ejecutados y cualquier validación que no pudo
   realizarse.

## Límites de las capas

- `controllers`: solo endpoints REST, validación de entradas (Bean Validation),
  delegación a servicios y respuestas DTO. No contienen reglas de negocio ni
  acceden directamente a repositorios.
- `services`: reglas de negocio, coordinación de repositorios y conversión
  explícita entre entidades y DTO mediante el mapper.
- `repositories`: interfaces que extienden `PanacheRepository<Entity>` y
  operaciones de persistencia. Solo las crees cuando Panache haya sido pedido;
  no añadas persistencia implícitamente para satisfacer la estructura de
  paquetes.
- `models`: entidades y DTOs. Mantén separadas las entidades de persistencia
  de los contratos REST.
- `mappers`: clases mapper explícitas, sin introducir una librería adicional
  salvo que el usuario la solicite. Cada mapper convierte entity -> DTO y
  DTO -> entity; el service invoca el mapper.

## Entidades y DTOs

- Representa los DTOs con `record`, no con clases. Usa el mismo DTO público
  para request y response.
- Nunca incluyas en DTOs `password`, hashes/secretos ni campos de auditoría o
  equivalentes, incluidos `created_at`, `updated_at`, `create_at` y
  `update_at`. No serialices entidades directamente.
- Valida los campos de entrada con anotaciones de Jakarta Bean Validation y
  activa la validación en el controller con `@Valid`.
- El mapper debe mapear explícitamente los campos permitidos en ambas
  direcciones. No expongas campos de entidad excluidos al convertir la entidad
  a DTO.
- No guardes contraseñas en texto claro. Si una petición requiere aceptar o
  modificar credenciales, no las agregues al DTO compartido: aclara esa
  necesidad y propone un contrato de entrada específico y seguro antes de
  implementarlo.

## Persistencia bajo demanda

Cuando el usuario pida explícitamente Panache con PostgreSQL:

- Añade las extensiones `quarkus-hibernate-orm-panache` y
  `quarkus-jdbc-postgresql`, compatibles con la plataforma seleccionada.
- Crea repositories como interfaces que extienden
  `PanacheRepository<Entity>`.
- Configura la conexión PostgreSQL en `application.properties` usando
  propiedades externalizables; no inventes ni guardes credenciales reales.
- No habilites creación o actualización automática del esquema en producción.
  Usa una configuración segura para el perfil de producción y explica si se
  necesita definir una estrategia de migraciones.

## Cambios en proyectos existentes

Antes de editar, revisa las dependencias, paquetes, convenciones de nombres y
versión de Quarkus existentes. Añade solo la extensión necesaria para la
petición; la regla de persistencia bajo demanda sigue aplicando. Conserva los
contratos y el comportamiento existentes excepto cuando el usuario pida un
cambio explícito. Valida con el comando Maven Wrapper apropiado al proyecto.
