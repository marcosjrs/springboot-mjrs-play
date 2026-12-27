# Copilot Instructions

## Build and test

- Use the Gradle wrapper; on Windows run `.\gradlew.bat`.
- Run the application with `.\gradlew.bat bootRun`.
- Compile the source sets with `.\gradlew.bat classes`.
- Build the project and executable JAR with `.\gradlew.bat build`.
- Run the complete test suite with `.\gradlew.bat test`.
- Run one test class with `.\gradlew.bat test --tests com.mjrs.play.MjrsPlayApplicationTests`.
- Run one test method with `.\gradlew.bat test --tests "com.mjrs.play.MjrsPlayApplicationTests.contextLoads"`.
- Create only the Spring Boot JAR with `.\gradlew.bat bootJar`.
- No lint or formatting task is configured.

The project uses Java 25 and Gradle 9.9.4. Tests use JUnit Platform.

## Architecture

This is a Spring Boot 4.2.1 web application using LangChain4j for Gemini integration.

- `src/main/java/com/mjrs/play/MjrsPlayApplication.java` is the Spring Boot entry point.
- `src/main/java/com/mjrs/play/web/controller/HelloController.java` exposes REST endpoints. `server.servlet.context-path=/api` prefixes them, so `@GetMapping("/hello")` is available at `/api/hello`.
- `src/main/java/com/mjrs/play/domain/service/MjrsPlayAiService.java` is the LangChain4j `@AiService` interface. Add prompt interfaces and prompt templates in this package.
- `src/main/resources/application.properties` contains the shared application configuration.
- `src/main/resources/application-prod.properties` reads the Gemini key from `${GEMINI_API_KEY}`.
- `src/main/resources/application-with-key.properties` is a local profile configuration and is ignored by Git.
- `src/test/java/com/mjrs/play/MjrsPlayApplicationTests.java` contains the Spring context test.

## Repository conventions

- Use constructor injection for Spring dependencies and configuration values.
- Use LangChain4j `@AiService` interfaces for AI operations; put prompt text in `@UserMessage` templates and named substitutions in `@V("name")` parameters.
- Keep Spring configuration in `src/main/resources/application-*.properties`.
- For local development, set `GEMINI_API_KEY` in the shell rather than adding credentials to tracked configuration.
- The production profile should reference secrets through environment variables, for example `${GEMINI_API_KEY}`.
- Do not commit API keys or credentials. The `application-with-key.properties` profile is intentionally excluded from Git.
