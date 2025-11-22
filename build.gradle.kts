// build.gradle.kts (NÍVEL DO PROJETO - ROOT)

plugins {
    // Definimos a versão do Plugin do Android (AGP) e Kotlin AQUI.
    // Usamos 'apply false' porque o plugin será aplicado nos módulos.

    // Utilize a versão do Android Gradle Plugin compatível com o seu Studio:
    id("com.android.application") version "8.2.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false

    // Se o seu projeto tivesse um módulo de biblioteca:
    // id("com.android.library") version "8.2.2" apply false
}