# Copilot instructions for this repository

## Build and test commands

- `mvn compile` compiles the project.
- `mvn test` runs the current test suite.
- `mvn -Dtest=BubbleTest test` runs the existing test class only.
- `mvn package` builds `target\sort-1.0-SNAPSHOT.jar`.
- No lint, formatter, or static-analysis command is configured in `pom.xml`.

## High-level architecture

- This is a small Maven `jar` project rooted at package `io.github.sbracely`.
- `src\main\java\io\github\sbracely\Main.java` is the top-level driver class. It is currently a minimal placeholder, not a conventional `public static void main(String[] args)` CLI entrypoint.
- Sorting implementations live in `src\main\java\io\github\sbracely\strategy`. `Bubble` is the only concrete algorithm in the repository today.
- Tests mirror the production package layout under `src\test\java`; strategy tests belong in `io.github.sbracely.strategy`.

## Key conventions

- Implement algorithms as stateless utility classes with `public static` methods rather than object instances or service layers.
- Sorting methods mutate the input array in place.
- Preserve the current guard-clause pattern for no-op inputs (`null` or empty arrays return immediately).
- Keep algorithm code in the `strategy` package and keep `Main` thin.
- The build is intentionally close to Maven defaults: there are no custom plugins, profiles, lint tasks, or helper docs/config files in the repository right now.
- The Java baseline is defined directly in `pom.xml` with `maven.compiler.source` and `maven.compiler.target` both set to `25`; do not silently downgrade it.

## Current test-state caveat

- `pom.xml` does not declare an explicit test framework dependency. `mvn test` currently succeeds because Surefire auto-detects a JUnit 3 provider, and the checked-in `BubbleTest` class contains no executable tests, so the suite reports `Tests run: 0`.
