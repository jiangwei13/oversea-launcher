plugins {
    `java`
}

sourceSets {
    main {
        java.srcDir("../../third-module/build_tools/blackobfuscator_plugin/src")
        resources.srcDir("../../third-module/build_tools/blackobfuscator_plugin/resources")
        java.srcDir("../../third-module/build_tools/kotlin_metadata_stripper/src")
        resources.srcDir("../../third-module/build_tools/kotlin_metadata_stripper/resources")
    }
}

repositories {
    google()
    mavenCentral()
    mavenLocal()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    // StringFog 自定义算法实现依赖库
    implementation("com.github.megatronking.stringfog:interface:5.0.0")
    implementation(gradleApi())
    // BlackObfuscator dex 混淆工具
    implementation("com.github.CodingGay.BlackObfuscator:dex-tools:2.1") {
        exclude(group = "com.google.guava", module = "guava")
    }
    implementation("com.google.guava:guava:32.0.1-jre")
}
