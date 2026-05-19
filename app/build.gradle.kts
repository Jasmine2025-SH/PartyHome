plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.systop.party4"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.systop.party4"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        viewBinding = true
    }
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)

    // okHttp 核心依赖
    implementation(libs.okhttp)
// 可选：Gson 解析 JSON（建议添加，方便解析返回结果）
    implementation(libs.gson)
// 加载动图
    implementation(libs.android.gif.drawable)

    // AndroidX 空安全注解
    //noinspection UseTomlInstead
    implementation("androidx.annotation:annotation:1.9.1")

    // SwipeRefreshLayout 下拉刷新（AndroidX 官方库）
    implementation(libs.swiperefreshlayout)

    // CircleImageView 圆形头像
    implementation(libs.circleimageview)

}