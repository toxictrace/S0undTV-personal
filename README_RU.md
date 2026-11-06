# S0undTV beta_147 — кандидат восстановленного Android-проекта

**Статус: структура проекта и source set восстановлены; сборка НЕ подтверждена.** Это не готовый APK и не подтверждение полной эквивалентности оригиналу.

## Что включено

- `app/src/main/AndroidManifest.xml` — манифест из beta_147.
- `app/src/main/res` — 1767 декодированных Android-ресурсов.
- `app/src/main/assets` — 22 assets из APK.
- `app/src/main/java` — 6433 Java-файла: основной результат JADX 1.5.6 плюс отдельно восстановленные app-компоненты и пропущенные классы.
- `app/src/main/jniLibs` — 12 native libraries для четырёх ABI.
- `app/src/main/resources` — runtime-ресурсы, META-INF и Joda-Time timezone data.
- `reverse-engineering/` — оригинальный APK, JADX mapping, dependency metadata, resource map, ключевые классы и отчёты.
- `.github/workflows/android-build.yml` — диагностическая сборка через GitHub Actions.

## Проверки

- Все 34 app-компонента из AndroidManifest имеют соответствующий Java-файл.
- В source set 620 Java-пакетов.
- Не разрешены несколько optional/compileOnly импортов; точные версии не подтверждены и не подставлены наугад. Подробности: `reverse-engineering/DEPENDENCY_GAPS_RU.md`.
- В декомпилированных файлах есть ошибки и заглушки JADX. Подробности: `reverse-engineering/RECONSTRUCTION_STATUS_RU.md`.

## Ограничения

1. APK не содержит оригинальные исходники, Gradle-файлы, тесты и точные координаты всех compileOnly зависимостей.
2. JADX восстанавливает Java-представление, но не исходный Kotlin, комментарии и исходные имена во всех случаях.
3. Сборка пока не проверялась. В рабочей среде нет Android SDK и установленного Gradle; workflow предназначен для первой проверки в GitHub Actions.
4. Сторонние библиотеки из APK включены как декомпилированные исходники, чтобы избежать дублирования с Maven-артефактами. Отдельные optional зависимости остаются нерешёнными.
5. `applicationId` и package сохранены как `com.s0und.s0undtv` для baseline. Установка рядом с оригиналом потребует отдельного изменения applicationId и связанных authorities после baseline.
6. Архив содержит оригинальный APK и декомпилированные сторонние компоненты. Не загружать его в публичный репозиторий и не распространять без проверки прав и лицензий.

## Исходная версия

- package: `com.s0und.s0undtv`
- versionName: `beta_147`
- versionCode: `147`
- minSdk: `23`
- targetSdk: `37`
- compileSdk: `37`

## Следующий обязательный этап

Разрешить подтверждённые compileOnly зависимости, запустить GitHub Actions и исправлять ошибки компиляции небольшими группами. Функциональность не менять до успешной baseline-сборки.
