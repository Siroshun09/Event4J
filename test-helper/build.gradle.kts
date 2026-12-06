plugins {
    alias(libs.plugins.jcommon)
}

jdk { release = 21 }
tests { junit(libs.junit.bom) }

dependencies {
    implementation(projects.event4jApi)
    compileOnly(libs.annotations)
}
