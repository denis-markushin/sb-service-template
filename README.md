# Service Template

- [Stack](#stack)
- [How to use](#how-to-use)
  - [Interactive mode](#interactive-mode)
  - [Batch Mode](#batch-mode)
  - [Parameters](#parameters)

## Stack

Generated services build on JDK 25 with the `org.demalab.spring-service` plugin 2.0.0
and take library versions from the `org.demalab:catalog:7.0.0` version catalog, aliased as `dema`.
Release notes: [common-libs 7.0.0](https://github.com/denis-markushin/common-libs/releases/tag/v7.0.0),
[gradle-plugins 2.0.0](https://github.com/denis-markushin/gradle-plugins/releases/tag/v2.0.0).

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