plugins {
    id("org.openjfx.javafxplugin") version "0.1.0"
    application
}

tasks.compileJava {
    options.release.set(21)
}

// tag::repositories[]
repositories {
    maven { url = uri("https://maven.macrofocus.com/releases") }
    mavenCentral()

    // Jetpack Compose
    maven { url = uri("https://packages.jetbrains.team/maven/p/cmp/dev") }

    google()
}
// end::repositories[]

javafx {
    val javaFxVersion = project.property("javaFxVersion") as String
    version = javaFxVersion
    modules("javafx.graphics", "javafx.controls")
}

// tag::attribute[]
// Picks the javafx variants of the libraries of Macrofocus, which also have those of Compose, Android and the browser
val frameworkAttribute = Attribute.of("mkui", String::class.java)
configurations.all {
    attributes.attribute(frameworkAttribute, "javafx")
}
// end::attribute[]
dependencies {
    val localDependencies = project.findProperty("localDependencies") as String?
    if(localDependencies != null && localDependencies.toBoolean()) {
        implementation(project(":macrofocus-common"))
        implementation(project(":molap"))
        implementation(project(":mkui"))
        implementation(project(":treemap"))
    } else {
        // tag::dependencies[]
        val macrofocusVersion = project.property("macrofocusVersion") as String
        implementation("org.macrofocus:macrofocus-common:$macrofocusVersion")
        implementation("org.molap:molap:$macrofocusVersion")
        implementation("org.mkui:mkui-javafx:$macrofocusVersion")
        implementation("com.treemap:treemap-javafx:$macrofocusVersion")
        // end::dependencies[]
    }
}

application {
    mainClass.set("Demo")
}

distributions {
    main {
//        distributionBaseName.set("someName")
        contents {
            from(".") {
                exclude(".gradle/**")
                exclude("build/**")
                exclude("yarn.lock")
                // The application of an unzipped distribution, made again by the build
                exclude("bin/**", "lib/**")
            }
            // Gradle 9 normalizes the permissions in archives (0644): ./gradlew must stay executable
            filesMatching("**/gradlew") { permissions { unix("755") } }

//            from("TreeMap API for Java-JavaFX Developer Guide.pdf")

//            from("dokka") {
//                into("dokka")
//            }
        }
    }
}