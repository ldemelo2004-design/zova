plugins { kotlin("multiplatform"); id("com.android.library") }
kotlin {
    androidTarget()
    jvm()
    listOf(iosArm64(), iosSimulatorArm64(), iosX64()).forEach { target ->
        target.binaries.framework { baseName = "ZovaCore"; isStatic = true }
    }
    sourceSets { commonTest.dependencies { implementation(kotlin("test")) } }
}
android { namespace = "social.zova.core"; compileSdk = 35; defaultConfig { minSdk = 26 } }
