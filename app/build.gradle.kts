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

apply(plugin = "com.google.gms.google-services")
apply(plugin = "com.google.firebase.crashlytics")
apply(plugin = "top.niunaijun.blackobfuscator")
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

    namespace = "com.tessera.launcher"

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
        "com.tessera.launcher" to "com.tessera.launcher",
    )
    moveDir = hashMapOf()
}

// BlackObfuscator DEX 控制流混淆配置
the<top.niunaijun.blackobfuscator.BlackObfuscatorExtension>().apply {
    // 仅 release 构建时启用
    setEnabled(gradle.startParameter.taskNames.any { it.lowercase().contains("release") })
    setDepth(1)
    // xmlClassGuard 产出的映射，供本地插件回填原始/变更后的包名前缀
    setMappingFile(file("xml-class-mapping.txt"))
    // Kotlin object/companion 的静态初始化对 verifier 很敏感，dex 级变换默认跳过这些结构
    setSkipStaticInitializer(true)
    setSkipKotlinSynthetic(true)
    setSkipKotlinSingletonLikeClasses(true)
    setSkipInnerClasses(true)
    setSkipAndroidComponents(false)
    setSkipCallbackLikeClasses(true)
    // 需要混淆的包前缀，最终是否进入 dex 控制流混淆还会经过 Kotlin 安全过滤
    setObfClass("")
}

detekt {
    baseline = file("detekt-baseline.xml")
    config.setFrom("$rootDir/detekt.yml")
    buildUponDefaultConfig = true
    allRules = false
}

dependencies {
    implementation(libs.fossify.commons)
    implementation(project(":oversea_base_module"))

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
