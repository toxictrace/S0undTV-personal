# Неразрешённые compile-time зависимости

Проверка import-строк во всех Java-файлах после добавления восстановленных классов показывает 17 импортов, которые не представлены отдельными Java-пакетами внутри текущего набора исходников. Часть из них относится к Android Framework и предоставляется Android SDK.

## Android SDK / platform

- `android.R`
- `org.json.JSONObject`, `JSONArray`, `JSONException`
- `org.xmlpull.v1.XmlPullParser`, `XmlPullParserException`, `XmlPullParserFactory`

Эти типы не требуют Maven-зависимостей при сборке Android-приложения с соответствующим compileSdk.

## Внешние типы, требующие отдельного решения

- `org.joda.convert.FromString`, `org.joda.convert.ToString` — аннотации Joda Convert; точная версия зависимости не подтверждена APK.
- `org.conscrypt.Conscrypt` — optional TLS provider integration в OkHttp.
- `org.bouncycastle.jsse.BCSSLParameters`, `org.bouncycastle.jsse.BCSSLSocket` — optional Bouncy Castle JSSE integration в OkHttp.
- `kotlin.Metadata`, `kotlin.coroutines.Continuation`, `kotlin.jvm.internal.Intrinsics`, `org.jetbrains.annotations.NotNull` — Kotlin runtime/annotations, отсутствующие в декомпилированном source set.
- `kotlinx.coroutines.debug.internal.DebugProbesImpl` — coroutine debug integration.

Не добавлял Maven-версии наугад. Для личного baseline нужно подтвердить версии по исходной сборочной конфигурации или решить, какие optional integration-классы допустимо исключить. Kotlin Gradle Plugin 2.2.0 и kotlinx-coroutines 1.10.2 подтверждаются метаданными APK, но это не доказывает точную версию каждого вспомогательного артефакта.

## Уже восстановлено

- `androidx.work.impl.utils.ForceStopRunnable` извлечён отдельным запуском JADX с deobfuscation mapping.
- Классы `G6.e`, `L6.o`, `L6.p`, соответствующие `p061G6.C0737e`, `p106L6.C1580o`, `p106L6.C1581p`, извлечены отдельно, поскольку не попали в основной проход.

## Что нельзя считать подтверждённым

Это статический импорт-анализ, не результат компиляции. Часть отсутствующих типов может быть необязательной для конкретной конфигурации, а некоторые импорты могут оказаться артефактами декомпиляции. Финальное решение принимается по первой диагностике Gradle/Java compiler.
