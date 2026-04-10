pluginManagement {
    repositories {
        maven { setUrl("https://maven.aliyun.com/repository/gradle-plugin") }
        maven { setUrl("https://maven.aliyun.com/repository/google") }
        maven { setUrl("https://maven.aliyun.com/repository/central") }
        gradlePluginPortal()
        google()
        mavenCentral()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        maven { setUrl("https://maven.aliyun.com/repository/google") }
        maven { setUrl("https://maven.aliyun.com/repository/central") }
        maven { setUrl("https://maven.aliyun.com/repository/public") }
        google()
        mavenCentral()
        maven { setUrl("https://www.jitpack.io") }
        maven { setUrl("https://developer.hihonor.com/repo") }
        maven { setUrl("https://cboost.jfrog.io/artifactory/chartboost-mediation") }
        maven { setUrl("https://cboost.jfrog.io/artifactory/chartboost-ads") }
        maven { setUrl("https://artifact.bytedance.com/repository/pangle") }
        maven { setUrl("https://dl-maven-android.mintegral.com/repository/mbridge_android_sdk_oversea") }
        maven { setUrl("https://dl.bintray.com/inmobi-sdk/maven") }
        maven { setUrl("https://developer.huawei.com/repo/") }
        maven { setUrl("https://android-sdk.is.com/") }
        mavenLocal()
    }
}
rootProject.name = "Launcher"
include(":app")
include(":build_tools")
project(":build_tools").projectDir = file("../third-module/build_tools/build_tools")
include(":oversea_base_module")
project(":oversea_base_module").projectDir = file("../oversea_base_module")
includeBuild("../fossify-commons") {
    dependencySubstitution {
        substitute(module("com.tessera:commons")).using(project(":commons"))
    }
}
