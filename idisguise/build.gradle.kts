plugins {
    id("com.gradleup.shadow") version "9.3.1"
}

description = "Recode of the famous iDisguse plugin!"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:1.18.2-R0.1-SNAPSHOT")
    compileOnly("com.googlecode.json-simple:json-simple:1.1.1")

    implementation("org.bstats:bstats-bukkit:3.2.1")
    implementation("com.github.cryptomorin:XSeries:14.1.0")

    implementation(project(":idisguise-impl-v1_17_R1"))
    implementation(project(":idisguise-impl-v1_16_R3"))
    implementation(project(":idisguise-impl-v1_16_R2"))
    implementation(project(":idisguise-impl-v1_16_R1"))
    implementation(project(":idisguise-impl-v1_15_R1"))
    implementation(project(":idisguise-impl-v1_14_R1"))
    implementation(project(":idisguise-impl-v1_13_R2"))
    implementation(project(":idisguise-impl-v1_13_R1"))
    implementation(project(":idisguise-impl-v1_12_R1"))
    implementation(project(":idisguise-impl-v1_11_R1"))
    implementation(project(":idisguise-impl-v1_10_R1"))
    implementation(project(":idisguise-impl-v1_9_R2"))
    implementation(project(":idisguise-impl-v1_9_R1"))
    implementation(project(":idisguise-impl-v1_8_R3"))
    implementation(project(":idisguise-impl-v1_8_R2"))
    implementation(project(":idisguise-impl-v1_8_R1"))
}

tasks.shadowJar {
    archiveClassifier.set("")
    // Match the old shaded artifact name style.
    archiveBaseName.set("idisguise")

    dependencies {
        include(project(":idisguise-impl-v1_17_R1"))
        include(project(":idisguise-impl-v1_16_R3"))
        include(project(":idisguise-impl-v1_16_R2"))
        include(project(":idisguise-impl-v1_16_R1"))
        include(project(":idisguise-impl-v1_15_R1"))
        include(project(":idisguise-impl-v1_14_R1"))
        include(project(":idisguise-impl-v1_13_R2"))
        include(project(":idisguise-impl-v1_13_R1"))
        include(project(":idisguise-impl-v1_12_R1"))
        include(project(":idisguise-impl-v1_11_R1"))
        include(project(":idisguise-impl-v1_10_R1"))
        include(project(":idisguise-impl-v1_9_R2"))
        include(project(":idisguise-impl-v1_9_R1"))
        include(project(":idisguise-impl-v1_8_R3"))
        include(project(":idisguise-impl-v1_8_R2"))
        include(project(":idisguise-impl-v1_8_R1"))
        include(dependency("org.bstats:bstats-bukkit"))
        include(dependency("com.github.cryptomorin:XSeries"))
    }

    relocate("org.bstats.bukkit", "de.luisagrether.idisguise.io.bstats")
    relocate("com.cryptomorin.xseries", "de.luisagrether.idisguise.libs.xseries")

    exclude("META-INF/LICENSE*")
    exclude("META-INF/NOTICE*")
    exclude("META-INF/maven/**")
    exclude("META-INF/versions/**")
}

tasks.build {
    dependsOn(tasks.shadowJar)
}

tasks.jar {
    archiveClassifier.set("plain")
}

tasks.named<Javadoc>("javadoc") {
    // Mirror the old maven-javadoc-plugin config: only public API docs.
    source = sourceSets.main.get().allJava.matching {
        include("de/luisagrether/idisguise/api/**")
    }
}
