plugins {
    // نستخدم id لسحب الإضافات مع الإصدارات من ملف libs.versions.toml
    id("com.android.application") version libs.versions.agp.get() apply false
    id("org.jetbrains.kotlin.android") version libs.versions.kotlin.get() apply false
}
