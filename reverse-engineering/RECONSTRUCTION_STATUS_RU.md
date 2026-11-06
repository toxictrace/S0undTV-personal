# Статус восстановления S0undTV beta_147

## Выполнено

- Извлечены AndroidManifest, 1767 файлов `res`, 22 assets и 12 native `.so` для ABI `armeabi-v7a`, `arm64-v8a`, `x86`, `x86_64`.
- В проект включено 6417 Java-файлов основного прохода JADX.
- Отдельно восстановлены ключевые app-классы и недостающие компоненты манифеста.
- Проверены все 34 app-компонента, объявленные в AndroidManifest: соответствующие Java-файлы присутствуют.
- Добавлены три отсутствовавших обфусцированных класса, выявленных через импорт-анализ.
- Добавлены Gradle-конфигурация-кандидат и GitHub Actions workflow.

## Текущий объём

- 6433 Java-файла в candidate source set.
- 620 Java-пакетов.
- 1767 Android resource files.
- 22 assets.
- 12 native libraries.
- 34/34 app-компонента манифеста имеют соответствующий исходный файл.

## Блокеры

- Не подтверждены точные compileOnly зависимости для Joda Convert, Conscrypt, Bouncy Castle JSSE, Kotlin annotations/runtime и coroutine debug.
- 16 файлов содержат `JADX ERROR`.
- 52 файла содержат заглушки `Method not decompiled`.
- 578 файлов содержат `JADX WARN`.
- Полный JADX проход завершался с ошибками отдельных декомпиляторных проходов; для некоторых app-классов выполнено точечное восстановление.
- Сборка не запускалась: в рабочей среде отсутствуют Android SDK и установленный Gradle.

## Toolchain candidate

- AGP 9.1.1
- Gradle 9.3.1
- JDK 17
- compileSdk 37
- minSdk 23
- targetSdk 37

Совместимость AGP 9.1.1 с API 37 и требование Gradle 9.3.1/JDK 17 подтверждены официальной таблицей Android Developers: https://developer.android.com/build/releases/agp-9-1-0-release-notes

## Следующий этап

1. Добавить только подтверждённые compileOnly зависимости либо исключить только действительно optional source files.
2. Запустить `:app:assembleDebug` в GitHub Actions.
3. Разбирать ошибки компиляции партиями, не меняя поведение приложения.
4. После успешной сборки установить APK на Android TV и сравнить основные сценарии с beta_147.
