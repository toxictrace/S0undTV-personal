# Неразрешённые compile-time зависимости

Статический import-анализ выявил типы, которых нет в текущем декомпилированном source set.

## Android SDK

Следующие типы предоставляет Android SDK и они не требуют отдельных Maven-зависимостей при корректном compileSdk:

- android.R
- org.json.*
- org.xmlpull.v1.*

## Внешние типы

- org.joda.convert.FromString / ToString
- org.conscrypt.Conscrypt
- org.bouncycastle.jsse.BCSSSLParameters / BCSSLSocket
- kotlin.Metadata, kotlin.coroutines.Continuation, kotlin.jvm.internal.Intrinsics
- org.jetbrains.annotations.NotNull
- kotlinx.coroutines.debug.internal.DebugProbesImpl

Точные версии всех артефактов не подтверждены. Не добавлять случайные версии до анализа фактической диагностики компилятора и метаданных APK.

Kotlin Gradle Plugin 2.2.0 и kotlinx-coroutines 1.10.2 встречаются в метаданных APK, но это само по себе не доказывает точные версии каждого вспомогательного артефакта.
