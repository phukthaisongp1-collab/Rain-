plugins {
    `java-library`
    alias(libs.plugins.kotlin.jvm)
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    api(libs.kotlinx.coroutines.core)
    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)
}


// Keep :core platform-neutral and independent from app/feature implementation packages.
tasks.register("verifyCoreDependencyBoundary") {
    group = "verification"
    description = "Reject Android and app/feature imports from the pure Kotlin core module."

    doLast {
        val forbiddenImports = listOf(
            Regex("""^\\s*import\\s+android(\\.|\\s)"""),
            Regex("""^\\s*import\\s+androidx(\\.|\\s)"""),
            Regex("""^\\s*import\\s+com\\.rain\\.(browser|feature)(\\.|\\s)""")
        )
        val violations = fileTree("src") {
            include("**/*.kt")
        }.files.flatMap { sourceFile ->
            sourceFile.readLines().mapIndexedNotNull { index, line ->
                if (forbiddenImports.any { it.containsMatchIn(line) }) {
                    "${sourceFile.path}:${index + 1}: $line"
                } else {
                    null
                }
            }
        }

        check(violations.isEmpty()) {
            "Core dependency boundary violations found:\\n${violations.joinToString("\\n")}"
        }
    }
}

tasks.named("check") {
    dependsOn("verifyCoreDependencyBoundary")
}
