plugins {
    `java-library`
    scala
}

description = "Test Suite for testing and documenting the Multitenancy features in Scala"

repositories {
    mavenCentral()
}

val scalaVersion = libs.versions.scala.get()

dependencies {
    // The compiler plugin does the work of the annotation processor. It is published once per full Scala version.
    scalaCompilerPlugins("io.micronaut.scala:micronaut-inject-scala_$scalaVersion:${libs.versions.micronaut.scala.get()}")
    // Provides the tenantId expression. The compiler plugin loads it from the compile classpath.
    testCompileOnly(projects.micronautMultitenancyAnnotations)

    testImplementation(libs.scala3.library)
    testRuntimeOnly(libs.micronaut.runtime.scala)

    testImplementation(projects.micronautMultitenancy)

    testImplementation(mn.micronaut.http.client)
    testImplementation(mn.micronaut.http.server.netty)
    testImplementation(mn.micronaut.jackson.databind)

    testImplementation(mnSecurity.micronaut.security)
    testImplementation(mnSecurity.micronaut.security.annotations)

    testImplementation(mnTest.micronaut.test.junit5)

    testRuntimeOnly(mnLogging.logback.classic)
    testRuntimeOnly(mnTest.junit.jupiter.engine)
    testRuntimeOnly(mnTest.junit.platform.suite)
}

// The compiler plugin finds expression contexts through META-INF, so it needs jars rather than classes directories
configurations.testCompileClasspath {
    attributes {
        attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.JAR))
    }
}

tasks.withType<ScalaCompile>().configureEach {
    // Without this Gradle asks for Java 8 bytecode, which Scala 3.9 rejects
    scalaCompileOptions.additionalParameters.add("-release:25")
    scalaCompileOptions.forkOptions.jvmArgs!!.add("--add-modules=java.compiler")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}
