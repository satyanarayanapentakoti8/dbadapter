pluginManagement {
    repositories {
        mavenLocal()
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/AbuDhabiCommercialBank/mobapp-backend-librepo")
            isAllowInsecureProtocol = true
            credentials {
                // Preferred way: use Gradle properties or environment variables
                // username = project.findProperty("gpr.user") as String? ?: System.getenv("GH_USERNAME")
                // password = project.findProperty("gpr.key") as String? ?: System.getenv("GH_TOKEN")

                // Hardcoded (less secure, not recommended)
                username = "GIT_Username"
                password = "GIT_Token"
            }
        }
    }
}

rootProject.name = "adapter-db"
