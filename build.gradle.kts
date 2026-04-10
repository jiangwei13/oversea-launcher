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
        classpath("com.github.megatronking.stringfog:gradle-plugin:5.2.0")
    }
}

extra["appConfig"] = mapOf(
    "HOST" to "",
    "privacyUrl" to (findProperty("PRIVACY_POLICY_URL")?.toString() ?: ""),
    "userUrl" to (findProperty("TERMS_OF_SERVICE_URL")?.toString() ?: ""),
    "DEBUG_APPID" to (findProperty("APP_ID")?.toString() ?: ""),
    "RELEASE_APPID" to (findProperty("APP_ID")?.toString() ?: ""),
    "DEBUG_SSK" to "",
    "RELEASE_SSK" to "",
    "isDebug" to "false",
    "logSwitch" to false,
    "buglyId" to "",
    "TradPlus_ID" to "CB94948BA3CBE894EB0558B1E3FFE211",
    "Admob_AppId" to "",
    "APPID" to (findProperty("APP_ID")?.toString() ?: ""),
    "FISRT_SPLASH" to "",
    "FIRST_REWORD" to "",
    "VERSIONNAME" to (findProperty("VERSION_NAME")?.toString() ?: ""),
    "umID" to "",
    "ad_LiveTime" to "2099-12-31 23:59:59",
    "ad_huawei_LiveTime" to "2099-12-31 23:59:59",
    "AF_APP_KEY" to "",
    "ADJUST_TOKEN" to ""
)

plugins {
    alias(libs.plugins.android).apply(false)
    alias(libs.plugins.kotlinAndroid).apply(false)
    alias(libs.plugins.ksp).apply(false)
    alias(libs.plugins.detekt).apply(false)
    id("com.google.gms.google-services") version "4.4.4" apply false
    id("com.google.firebase.crashlytics") version "3.0.6" apply false
}
