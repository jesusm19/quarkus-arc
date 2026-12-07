# Quarkus Best Practices

Skill para crear proyectos de API REST con Quarkus y mantener una arquitectura
en capas en proyectos existentes. Está pensado para usarse desde un asistente
de código compatible con skills de `SKILL.md`.

## Cuándo se activa

Usa el skill cuando solicites:

- Crear una API básica con Quarkus.
- Crear, agregar o modificar un entity, repository, service o controller de
  Quarkus.

Las instrucciones completas están en
[`.github/skills/quarkus-best-practices/SKILL.md`](.github/skills/quarkus-best-practices/SKILL.md).

## Qué establece

Para un proyecto nuevo, el skill indica generar desde
[Quarkus Code](https://code.quarkus.io), después de verificar en la
[documentación de Quarkus](https://quarkus.io) una versión estable `3.40.1` o
superior compatible con Java 25. La configuración objetivo es:

- Java 25, Maven y packaging `jar`.
- `groupId`: `com.jmgr.quarkus`.
- `artifactId` y nombre del proyecto: nombre del directorio del workspace.
- Paquete base: `com.jmgr.quarkus.{artifactId}.app`.
- Configuración mediante `application.properties`.
- Extensiones base: `quarkus-rest-jackson`, `quarkus-arc`,
  `quarkus-hibernate-validator` y `quarkus-smallrye-openapi`.
- Maven Wrapper y Quarkus Dev Mode para live coding, hot reload y Dev UI.

La arquitectura separa `controllers`, `services`, `repositories` y `models`,
con mappers explícitos en el paquete `mappers`. Los controllers exponen REST,
validan entradas y delegan a los services. Los DTOs son `record`, se usan en
request y response, y excluyen contraseñas, secretos y campos de auditoría.

## Persistencia solo bajo demanda

Hibernate ORM, Panache y PostgreSQL **no se agregan por defecto**. Se añaden
únicamente si se solicita persistencia; por ejemplo: «Agrega Panache con
PostgreSQL». En ese caso, las extensiones indicadas son
`quarkus-hibernate-orm-panache` y `quarkus-jdbc-postgresql`.

## Desarrollo

Cuando se genere una aplicación, el comando predeterminado para iniciarla en
modo desarrollo es:

```shell
./mvnw quarkus:dev
```

En Windows también puede usarse `.\mvnw.cmd quarkus:dev`. Los scripts `mvnw` y
`mvnw.cmd` se ubican en la raíz del proyecto generado; los archivos de soporte
del wrapper, dentro de `.mvn/wrapper/`.

## Estructura de este repositorio

```text
AGENTS.md
README.md
.github/
└── skills/
    └── quarkus-best-practices/
        └── SKILL.md
```

`AGENTS.md` registra el skill disponible y sus reglas de activación para este
workspace. Este repositorio contiene las instrucciones del skill; no incluye
una aplicación Quarkus generada.
