// tanghu-app-common build configuration
plugins {
    kotlin("multiplatform") version "1.9.22"
}

kotlin {
    jvm()
    
    sourceSets {
        val commonMain by getting {
            dependencies {
                // 通用依赖
            }
        }
        val commonTest by getting
    }
}
