# MJRS Play

Proyecto educativo desarrollado para practicar el curso **[Curso de Java Spring Boot](https://platzi.com/cursos/java-spring-boot)** de Platzi.

La aplicación construye una API REST con Spring Boot e integra Gemini mediante LangChain4j para generar un saludo personalizado a partir del nombre configurado en la aplicación.

## Tecnologías

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- LangChain4j 1.25.0-beta35
- Google AI Gemini
- Gradle 9.9.4
- JUnit Platform

## Requisitos

- JDK 25
- Una API key de Google AI Gemini
- Windows PowerShell para los comandos de este README

## Configuración

No publiques API keys en el repositorio ni compartas el valor de credenciales.

Define las variables de entorno antes de iniciar la aplicación:

```powershell
$env:API_KEY = "TU_API_KEY"
$env:DB_URL = "TU_DB_URL"
$env:DB_USERNAME = "TU_DB_USERNAME"
$env:DB_PASSWORD = "TU_DB_PASSWORD"
.\gradlew.bat bootRun
```


```cmd
set API_KEY=TU_API_KEY
set DB_USERNAME=marcos
set DB_URL=TU_URL_DB
set DB_PASSWORD=TU_PASS_DB
java -jar mjrs-play-1.0.0.jar
``

Para usar el perfil de producción:

```powershell
.\gradlew.bat bootRun --args="--spring.profiles.active=prod"
```

El perfil `prod` obtiene la clave y credenciales desde `API_KEY`, `DB_URL`, `DB_USERNAME` y `DB_PASSWORD`. El perfil `with-key` está pensado únicamente para configuración local y no debe versionarse.

## Ejecución

```powershell
.\gradlew.bat bootRun
```

Por defecto, la aplicación usa el contexto `/api`. El endpoint principal es:

```text
GET /api/hello
```

Ejemplo:

```powershell
curl http://localhost:8080/api/hello
```

El endpoint utiliza el nombre configurado en `spring.application.name` y lo envía a Gemini mediante el servicio LangChain4j.

## Compilación y pruebas

Compilar:

```powershell
.\gradlew.bat classes
```

Crear el JAR:

```powershell
.\gradlew.bat bootJar
```

Ejecutar todas las pruebas:

```powershell
.\gradlew.bat test
```

Ejecutar una clase de pruebas:

```powershell
.\gradlew.bat test --tests com.mjrs.play.MjrsPlayApplicationTests
```

Ejecutar un método de pruebas:

```powershell
.\gradlew.bat test --tests "com.mjrs.play.MjrsPlayApplicationTests.contextLoads"
```

## Arquitectura del proyecto

- `com.mjrs.play.MjrsPlayApplication`: clase principal de Spring Boot.
- `com.mjrs.play.web.controller`: controladores REST.
- `com.mjrs.play.domain.service`: interfaces de servicios de IA con LangChain4j.
- `src/main/resources/application*.properties`: configuración de la aplicación y perfiles.
- `src/test/java`: pruebas del contexto de Spring.

## Ruta educativa

Este repositorio acompaña ejercicios del [Curso de Java Spring Boot de Platzi](https://platzi.com/cursos/java-spring-boot), incluyendo:

- Configuración inicial de Spring Boot.
- Creación de endpoints REST.
- Uso de configuración y perfiles.
- Organización del código por capas.
- Integración de un modelo de IA con LangChain4j.
