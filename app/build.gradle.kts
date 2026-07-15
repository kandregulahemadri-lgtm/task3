plugins { alias(libs.plugins.android.application); alias(libs.plugins.kotlin.android); alias(libs.plugins.kotlin.compose); alias(libs.plugins.ksp) }
android { namespace = "com.example.fitnesstracker"; compileSdk = 35
  defaultConfig { applicationId = "com.example.fitnesstracker"; minSdk = 24; targetSdk = 35; versionCode = 1; versionName = "1.0" }
  buildTypes { release { isMinifyEnabled = false; proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro") } }
  compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }; kotlinOptions { jvmTarget = "17" }; buildFeatures { compose = true }
}
dependencies { implementation(libs.core); implementation(libs.activity.compose); implementation(libs.lifecycle.runtime); implementation(libs.lifecycle.runtime.compose); implementation(libs.lifecycle.viewmodel.compose); implementation(platform(libs.compose.bom)); implementation(libs.compose.ui); implementation(libs.compose.preview); implementation(libs.material3); implementation(libs.icons); implementation(libs.navigation); implementation(libs.room.runtime); implementation(libs.room.ktx); implementation(libs.datastore); ksp(libs.room.compiler); debugImplementation("androidx.compose.ui:ui-tooling") }
