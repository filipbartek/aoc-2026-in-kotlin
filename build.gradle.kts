plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}

dependencies {
    implementation("io.github.oshai:kotlin-logging:8.0.7")
    implementation("org.slf4j:slf4j-simple:2.0.20")
}
