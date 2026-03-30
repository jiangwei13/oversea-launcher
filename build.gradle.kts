buildscript {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
    dependencies {
        // XmlClassGuard 包名/类名混淆插件（需在 buildscript 中声明，因为依赖 AGP 的 ApplicationVariant）
        classpath("com.github.liujingxing:XmlClassGuard:1.2.5")
        // StringFog 字符串加密插件
        classpath("com.github.megatronking.stringfog:gradle-plugin:5.0.0")
    }
}

plugins {
    alias(libs.plugins.android).apply(false)
    alias(libs.plugins.kotlinAndroid).apply(false)
    alias(libs.plugins.ksp).apply(false)
    alias(libs.plugins.detekt).apply(false)
}
