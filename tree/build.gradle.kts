plugins {
    alias(libs.plugins.javaLib)
}

jdk { release = 21 }
tests { junit(libs.junit.bom) }

publication {
    description = "An event library for Java: a tree of event listeners."
    github("Siroshun09/Event4J")
    mit()
    developer("Siroshun09")
}

dependencies {
    api(projects.event4jApi)
    compileOnlyApi(libs.annotations)
    testImplementation(projects.event4jTestHelper)
}
