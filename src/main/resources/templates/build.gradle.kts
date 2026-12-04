plugins {
    alias(libs.plugins.dema.spring.service)
}

dependencies {
    // spring boot
    implementation("org.springframework.boot:spring-boot-starter-web") {
        exclude(module = "spring-boot-starter-tomcat")
    }
    implementation("org.springframework.boot:spring-boot-starter-jetty")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-actuator")

    // spring cloud
    implementation("org.springframework.cloud:spring-cloud-starter-config")

    // db
    implementation("org.liquibase:liquibase-core")
    runtimeOnly("org.postgresql:postgresql")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.testcontainers:testcontainers-junit-jupiter")
    testImplementation("org.testcontainers:testcontainers-postgresql")

    // third party libs
    implementation(dema.service.core)
    implementation(dema.bundles.jooq)
    implementation(libs.spring.doc)

    // graphql
    implementation(dema.bundles.graphql)
    testImplementation("com.netflix.graphql.dgs:graphql-dgs-spring-graphql-starter-test")

    runtimeOnly("io.micrometer:micrometer-registry-prometheus")

    testImplementation(dema.test.common)
}

platform {
    useMapstruct = true
    spring {
        useCloud = true
        netflixDgs {
            useNetflixDgs = true
        }
    }
}
