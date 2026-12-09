plugins {
    `java-library`
    id("net.kyori.indra")
}

indra {
    javaVersions {
        target(21)
    }
}

java {
    withSourcesJar()
}
