import com.github.megatronking.stringfog.plugin.StringFogMode
import xxv.mry.dkz.TOW

import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile
import org.jetbrains.kotlin.konan.properties.Properties
import java.io.FileInputStream

plugins {
    alias(libs.plugins.android)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.ksp)
    alias(libs.plugins.detekt)
}

apply(plugin = "top.niunaijun.blackobfuscator")
apply(plugin = "kotlin-metadata-stripper")

apply(plugin = "stringfog")

the<com.github.megatronking.stringfog.plugin.StringFogExtension>().apply {
    enable = true
    debug = false
    implementation = "com.stringfog.impl.CustomStringFogImpl"
    kg = TOW()
    mode = StringFogMode.base64
}
apply(plugin = "xml-class-guard")

val keystorePropertiesFile: File = rootProject.file("keystore.properties")
val keystoreProperties = Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(FileInputStream(keystorePropertiesFile))
}

fun hasSigningVars(): Boolean {
    return providers.environmentVariable("SIGNING_KEY_ALIAS").orNull != null
            && providers.environmentVariable("SIGNING_KEY_PASSWORD").orNull != null
            && providers.environmentVariable("SIGNING_STORE_FILE").orNull != null
            && providers.environmentVariable("SIGNING_STORE_PASSWORD").orNull != null
}

base {
    val versionCode = project.property("VERSION_CODE").toString().toInt()
    archivesName = "launcher-$versionCode"
}

android {
    compileSdk = project.libs.versions.app.build.compileSDKVersion.get().toInt()

    defaultConfig {
        applicationId = project.property("APP_ID").toString()
        minSdk = project.libs.versions.app.build.minimumSDK.get().toInt()
        targetSdk = project.libs.versions.app.build.targetSDK.get().toInt()
        versionName = project.property("VERSION_NAME").toString()
        versionCode = project.property("VERSION_CODE").toString().toInt()
        ksp {
            arg("room.schemaLocation", "$projectDir/schemas")
        }

        // 品牌配置（从 gradle.properties 读取，覆盖 commons 默认值）
        resValue("string", "app_name", project.property("APP_NAME").toString())
        resValue("string", "app_launcher_name", project.property("APP_LAUNCHER_NAME").toString())
        resValue("string", "brand_support_email", project.property("SUPPORT_EMAIL").toString())
        resValue("string", "brand_terms_of_service_url", project.property("TERMS_OF_SERVICE_URL").toString())
        resValue("string", "brand_privacy_policy_url", project.property("PRIVACY_POLICY_URL").toString())
        resValue("string", "brand_developer_store_url", project.property("DEVELOPER_STORE_URL").toString())
        resValue("string", "brand_github_url", project.property("GITHUB_URL").toString())
        resValue("string", "brand_reddit_url", project.property("REDDIT_URL").toString())
        resValue("string", "brand_telegram_url", project.property("TELEGRAM_URL").toString())
        resValue("string", "brand_website_url", project.property("WEBSITE_URL").toString())
    }

    signingConfigs {
        if (keystorePropertiesFile.exists()) {
            register("release") {
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
            }
        } else if (hasSigningVars()) {
            register("release") {
                keyAlias = providers.environmentVariable("SIGNING_KEY_ALIAS").get()
                keyPassword = providers.environmentVariable("SIGNING_KEY_PASSWORD").get()
                storeFile = file(providers.environmentVariable("SIGNING_STORE_FILE").get())
                storePassword = providers.environmentVariable("SIGNING_STORE_PASSWORD").get()
            }
        } else {
            logger.warn("Warning: No signing config found. Build will be unsigned.")
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    buildTypes {
        debug {
            applicationIdSuffix = ".debug"
            resValue("string", "app_launcher_name", project.property("APP_LAUNCHER_NAME").toString() + "_debug")
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            if (keystorePropertiesFile.exists() || hasSigningVars()) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    sourceSets {
        getByName("main").java.directories.add("src/main/kotlin")
    }

    compileOptions {
        val currentJavaVersionFromLibs = JavaVersion.valueOf(libs.versions.app.build.javaVersion.get())
        sourceCompatibility = currentJavaVersionFromLibs
        targetCompatibility = currentJavaVersionFromLibs
    }

    dependenciesInfo {
        includeInApk = false
    }

    packaging {
        resources {
            excludes += "META-INF/versions/9/OSGI-INF/MANIFEST.MF"
        }
    }

    androidResources {
        @Suppress("UnstableApiUsage")
        generateLocaleConfig = true
    }

    tasks.withType<KotlinCompile> {
        compilerOptions.jvmTarget.set(
            JvmTarget.fromTarget(project.libs.versions.app.build.kotlinJVMTarget.get())
        )
    }

    namespace = "xxv.egia.gjb"

    lint {
        checkReleaseBuilds = false
        abortOnError = true
        warningsAsErrors = false
        baseline = file("lint-baseline.xml")
        lintConfig = rootProject.file("lint.xml")
    }

    bundle {
        language {
            enableSplit = false
        }
    }
}

// XmlClassGuard 包名/类名混淆配置（参数由 ProguardBuilder 运行时替换）
configure<com.xml.guard.entensions.GuardExtension> {
    mappingFile = file("xml-class-mapping.txt")
    packageChange = hashMapOf(
        "com.tessera.launcher" to "xxv.egia.gjb",
    )
    moveDir = hashMapOf(
        "com.tessera.launcher.adapters" to "xxv.ltpj.kusza",
        "com.tessera.launcher.fragments" to "xxv.ltpj.kusza.jlj",
        "com.tessera.launcher.dialogs" to "xxv.ziiwk.rumiv",
        "com.tessera.launcher.databases" to "xxv.gbbt.pulg",
        "com.tessera.launcher.activities" to "xxv.roiv.xzis",
        "com.tessera.launcher.interfaces" to "xxv.gyhp.lncty",
        "com.tessera.launcher.extensions" to "xxv.ltpj.kusza.jlj.hyu",
        "com.tessera.launcher.helpers" to "xxv.mbe.cscub",
        "com.tessera.launcher.views" to "xxv.ziiwk.rumiv.zhoi",
        "com.tessera.launcher.models" to "xxv.dvg.nuld",
    )
}

// BlackObfuscator DEX 控制流混淆配置
the<top.niunaijun.blackobfuscator.BlackObfuscatorExtension>().apply {
    setEnabled(gradle.startParameter.taskNames.any { it.lowercase().contains("release") })
    setDepth(3)
    setMappingFile(file("xml-class-mapping.txt"))
    setSkipStaticInitializer(true)
    setSkipKotlinSynthetic(true)
    setSkipKotlinSingletonLikeClasses(true)
    setSkipInnerClasses(false)
    setSkipAndroidComponents(false)
    setSkipCallbackLikeClasses(false)
    setObfClass("xxv")
    setBlackClass(listOf(
        "top.niunaijun.black",
        "androidx",
        "com.google",
        "com.facebook",
        "com.applovin",
        "com.unity3d",
        "com.ironsource",
        "com.chartboost",
        "com.mbridge",
        "com.pangle",
        "com.tradplusad",
        "com.bigossp",
        "com.vungle",
        "com.inmobi",
        "com.huawei",
        "com.hihonor",
        "com.adjust",
        "com.appsflyer",
        "com.tencent",
        "com.squareup",
        "com.jakewharton",
        "com.github",
        "com.fyber",
        "com.smartdigimkttech",
        "com.thinkup",
        "com.mi",
        "com.miui",
        "com.android",
        "org.greenrobot",
        "org.jetbrains",
        "io.reactivex",
        "io.github",
        "kotlin",
        "kotlinx.coroutines",
        "com.stringfog",
    ))
}

the<tools.metadatastripper.MetadataStripExtension>().apply {
    setEnabled(gradle.startParameter.taskNames.any { it.lowercase().contains("release") })
    setObfPrefix("xxv")
}

detekt {
    baseline = file("detekt-baseline.xml")
    config.setFrom("$rootDir/detekt.yml")
    buildUponDefaultConfig = true
    allRules = false
}

dependencies {
    implementation("com.github.megatronking.stringfog:xor:5.0.0")
    implementation("com.github.megatronking.stringfog:interface:5.0.0")
    implementation(libs.fossify.commons)

    implementation(libs.bundles.room)
    ksp(libs.androidx.room.compiler)
    detektPlugins(libs.compose.detekt)
}

// 一键混淆命令：./gradlew proguardObfuscate
tasks.register("proguardObfuscate") {
    group = "package"
    description = "执行完整的代码混淆流程（包名重命名、字符串加密、垃圾代码注入、控制流混淆）"
    doLast {
        val jarFile = rootProject.file("../third-module/build_tools/jiagu/dynamic_builder.jar")
        if (!jarFile.exists()) {
            throw GradleException("dynamic_builder.jar 不存在: ${jarFile.absolutePath}，请先执行 :build_tools:jar")
        }
        val ksProps = Properties().apply {
            val f = rootProject.file("keystore.properties")
            if (f.exists()) load(f.inputStream())
        }
        val pkg = project.property("APP_ID").toString()
        val ks = rootProject.file(ksProps.getProperty("storeFile", "")).absolutePath
        val ksAlias = ksProps.getProperty("keyAlias", "")
        val ksPass = ksProps.getProperty("keyPassword", "")

        exec {
            workingDir = rootProject.projectDir
            commandLine(
                "java", "-jar", jarFile.absolutePath,
                "--pkg=$pkg",
                "--proguard",
                "--app-module=app",
                "--ks=$ks",
                "--ks-key-alias=$ksAlias",
                "--ks-pass=$ksPass"
            )
        }
    }
}
