package com.rain.core.contract

import org.junit.Assert.assertTrue
import org.junit.Test
import java.nio.file.Files
import java.nio.file.Paths

class CoreDependencyBoundaryTest {
    @Test
    fun coreSourceDoesNotDependOnAndroidOrFeaturePackages() {
        val sourceRoot = Paths.get("src")
        assertTrue("Core source directory must exist", Files.isDirectory(sourceRoot))

        val forbiddenImports = listOf(
            Regex("""^\s*import\s+android(\.|\s)"""),
            Regex("""^\s*import\s+androidx(\.|\s)"""),
            Regex("""^\s*import\s+com\.rain\.(browser|feature)(\.|\s)""")
        )
        val violations = Files.walk(sourceRoot).use { paths ->
            paths.filter { Files.isRegularFile(it) && it.toString().endsWith(".kt") }
                .flatMap { file ->
                    Files.readAllLines(file).stream().mapIndexed { index, line ->
                        if (forbiddenImports.any { it.containsMatchIn(line) }) {
                            "${file}:${index + 1}: ${line}"
                        } else {
                            null
                        }
                    }.filter { it != null }
                }
                .toList()
        }

        assertTrue(
            "Core dependency boundary violations:\n${violations.joinToString("\n")}",
            violations.isEmpty()
        )
    }
}
