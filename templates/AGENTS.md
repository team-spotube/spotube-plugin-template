# {{serviceDisplayName}} Spotube Plugin

## Project

Kotlin Multiplatform Spotube plugin generated from the Spotube plugin template. API adapters follow the current `plugin_interfaces` contracts; provider-specific methods intentionally begin as TODOs.

## Build and test

```bash
./gradlew :{{moduleName}}:jsBrowserTest
./gradlew :{{moduleName}}:jsBrowserDistribution
./gradlew :{{moduleName}}:jvmTest
./gradlew :{{moduleName}}:check
```

## Structure

- `commonMain`: shared provider and Spotube API implementations
- `jsMain`: Zipline plugin entry point
- `jvmTest`: JVM integration tests
- `spotubePlugin {}` in the module Gradle build: Spotube plugin metadata. Keep `cookieDomains` in sync with every host passed to `webViewAPI.getCookies` or scripted with `webViewAPI.evaluateJavaScript`; the host app refuses undeclared hosts. Set `configurable = true` and override `CoreAPI.configure()` to expose a WebView settings UI. If generated with `--newpipe`, `service.newPipeAPI` is the host-provided fallback extractor.

Package namespace: `{{packageName}}`
