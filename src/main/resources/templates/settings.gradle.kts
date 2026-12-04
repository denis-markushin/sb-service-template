rootProject.name = settings.extra["name"].toString()

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenLocal()
    }
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        mavenLocal()
    }
    versionCatalogs {
        create("dema") {
            from("org.demalab:catalog:7.0.0")
        }
    }
}
