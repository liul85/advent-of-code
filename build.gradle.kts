plugins {
    java
    application
}

group = "aoc"
version = "2026.0.0"

val aocYear = providers.gradleProperty("aocYear").get()
val aocLastDay = providers.gradleProperty("aocLastDay").get()

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass = "aoc.App"
}

tasks.test {
    useJUnitPlatform()
    workingDir = rootProject.projectDir
    systemProperty("aoc.year", aocYear)
    systemProperty("aoc.lastDay", aocLastDay)
}

tasks.named<JavaExec>("run") {
    workingDir = rootProject.projectDir
    systemProperty("aoc.year", aocYear)
    systemProperty("aoc.lastDay", aocLastDay)
}

fun aocExec(taskName: String, command: String) =
    tasks.register<JavaExec>(taskName) {
        group = "aoc"
        description = "AoC CLI: $command"
        classpath = sourceSets["main"].runtimeClasspath
        mainClass = "aoc.App"
        workingDir = rootProject.projectDir
        systemProperty("aoc.year", aocYear)
        systemProperty("aoc.lastDay", aocLastDay)

        // Use gradleProperty so task names like "download" are not mistaken for -P flags.
        val dayProp = providers.gradleProperty("day")
        val downloadFlag = providers.gradleProperty("download")
        val overwriteFlag = providers.gradleProperty("overwrite")

        argumentProviders.add {
            buildList {
                add(command)
                if (dayProp.isPresent) {
                    add(dayProp.get())
                }
                if (downloadFlag.map { !it.equals("false", ignoreCase = true) }.getOrElse(false)) {
                    add("--download")
                }
                if (overwriteFlag.map { !it.equals("false", ignoreCase = true) }.getOrElse(false)) {
                    add("--overwrite")
                }
            }
        }
    }

aocExec("scaffold", "scaffold")
aocExec("download", "download")
aocExec("read", "read")
aocExec("solve", "solve")

tasks.register<JavaExec>("all") {
    group = "aoc"
    description = "Run all scaffolded day solutions"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "aoc.App"
    workingDir = rootProject.projectDir
    systemProperty("aoc.year", aocYear)
    systemProperty("aoc.lastDay", aocLastDay)
    args = listOf("all")
}

tasks.register<JavaExec>("today") {
    group = "aoc"
    description = "Scaffold, download, and read today's puzzle (AoC timezone)"
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "aoc.App"
    workingDir = rootProject.projectDir
    systemProperty("aoc.year", aocYear)
    systemProperty("aoc.lastDay", aocLastDay)
    args = listOf("today")
}
