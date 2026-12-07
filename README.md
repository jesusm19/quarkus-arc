# quarkus-arc

Proyecto Maven con Quarkus 3.40.2 (LTS) y Java 25. Incluye REST con Jackson,
ArC, Bean Validation y OpenAPI.

## Desarrollo

En Windows, inicia el modo de desarrollo con:

```shell
.\mvnw.cmd quarkus:dev
```

El endpoint de ejemplo responde en `GET http://localhost:8080/hello`:

```json
{"message":"Hola desde Quarkus"}
```

La Dev UI está disponible en `/q/dev-ui/` y Swagger UI en `/q/swagger-ui/`.
Ejecuta las pruebas con `.\mvnw.cmd test`.

## Estructura de la aplicación

```text
src/main/java/com/jmgr/quarkus/quarkusarc/app/
├── controllers/
├── models/
├── repositories/
└── services/
```

El segmento `quarkusarc` normaliza el nombre `quarkus-arc`, ya que los guiones
no son válidos en identificadores de paquetes Java. No se agrega persistencia
por defecto.

## Skill Quarkus Best Practices

Este workspace también conserva el skill para crear proyectos de API REST con
Quarkus y mantener una arquitectura en capas. Está pensado para usarse desde un
asistente de código compatible con skills de `SKILL.md`.

Usa el skill cuando solicites crear una API básica o crear, agregar o modificar
un entity, repository, service o controller de Quarkus. Las instrucciones
completas están en
[`.github/skills/quarkus-best-practices/SKILL.md`](.github/skills/quarkus-best-practices/SKILL.md).

La aplicación se generó desde [Quarkus Code](https://code.quarkus.io) con
Quarkus 3.40.2 LTS, Java 25, Maven, `groupId` `com.jmgr.quarkus` y `artifactId`
`quarkus-arc`. Usa las extensiones `quarkus-rest-jackson`, `quarkus-arc`,
`quarkus-hibernate-validator` y `quarkus-smallrye-openapi`.

La arquitectura separa `controllers`, `services`, `repositories` y `models`,
con mappers explícitos en el paquete `mappers` cuando son necesarios. Los
controllers exponen REST, validan entradas y delegan a los services. Los DTOs
son `record` y excluyen contraseñas, secretos y campos de auditoría.

Hibernate ORM, Panache y PostgreSQL no se agregan por defecto; se añaden
únicamente si se solicita persistencia.
