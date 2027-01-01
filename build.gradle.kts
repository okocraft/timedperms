plugins {
    `java-library`
    alias(libs.plugins.paperPlugin)
}

group = "net.okocraft"
version = "1.0.0"

repositories {
    mavenCentral()
    maven("https://repo.extendedclip.com/releases/")
    maven("https://oss.sonatype.org/content/repositories/snapshots")
}

paperPlugin {
    paper(libs.paper.api)
    paperDescriptor()
    jarName = "TimedPerms-${project.version}"
}

dependencies {
    compileOnly(libs.placeholderapi)
    compileOnly(libs.luckperms.api)

    compileOnly(libs.configurate.yaml)
    implementation(libs.mcmsgdef)
}

tasks.shadowJar {
    relocate("dev.siroshun.mcmsgdef", "${project.group}.${project.name.lowercase()}.lib.mcmsgdef")
    manifest {
        attributes("paperweight-mappings-namespace" to "mojang")
    }
}

tasks.processResources {
    // The loader downloads the same Configurate version that the plugin is compiled against.
    val configurateVersion = libs.versions.configurate.get()
    inputs.property("configurateVersion", configurateVersion)
    filesMatching("configurate-yaml-version.txt") {
        expand("version" to configurateVersion)
    }
}
