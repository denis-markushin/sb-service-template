# Service Template

- [Stack](#stack)
- [Migrating to Gradle Plugins 3.0.0](#migrating-to-gradle-plugins-300)
- [How to use](#how-to-use)
  - [Interactive mode](#interactive-mode)
  - [Batch Mode](#batch-mode)
  - [Parameters](#parameters)

## Stack

Generated services build on JDK 25. The version of `org.demalab.spring-service` comes from the
[template's Gradle version catalog](src/main/resources/templates/gradle/libs.versions.toml).
The Common Libs version comes from the `dema` catalog import in the
[template's Gradle settings](src/main/resources/templates/settings.gradle.kts).

## Migrating to Gradle Plugins 3.0.0

For a service generated with Gradle Plugins 2.0.0, update `dema-plugins` in the service's
`gradle/libs.versions.toml`. Verify that `settings.gradle.kts` lists `mavenCentral()` and any other
dependency repositories the service uses under `dependencyResolutionManagement.repositories`.
Gradle Plugins 3.0.0 removes the automatic `mavenCentral()` and `mavenLocal()` declarations.
The current template already declares both repositories in its settings. See the
[Gradle Plugins migration guide](https://github.com/denis-markushin/gradle-plugins#migrating-from-200-to-300).

## How to use

### Interactive mode

```bash
./gradlew cleanArch generate -i
```

### Batch Mode

```bash
./gradlew cleanArch generate -i -Dtarget=generated -Dgroup=ru.easyway.demo -Dname=projects -Dversion=1.0.0-SNAPSHOT
```

Then run `./gradlew spotlessApply` once in the generated service: import order depends on `group` and `name`.

### Parameters

#### Prompted

The Following parameters will be asked if not available in system properties

| Param   | Description                                         | Default      |
|---------|-----------------------------------------------------|--------------|
| group   | group name in Gradle or Maven, *Mandatory*          |              |
| name    | name in Gradle, of artifactId in Maven, *Mandatory* |              |
| version | asked by the generator but unused: the service takes its version from git tags | 1.0-SNAPSHOT |

#### Won't Be Prompted

Following parameters will NOT be prompted, if not available in system properties.

| Param           | Description                                                                                     | Default                        |
|-----------------|-------------------------------------------------------------------------------------------------|--------------------------------|
| templates       | The folder path where template locates, *Mandatory*                                             | `src/main/resources/templates` |
| failIfFileExist | Fail if there are files with the same name exist in the `generated` folder; otherwise overwrite | `true`                         |
