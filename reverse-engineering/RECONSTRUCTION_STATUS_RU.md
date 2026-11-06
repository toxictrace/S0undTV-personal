# Статус восстановления S0undTV beta_147

## Выполнено

- Извлечены AndroidManifest, Android-ресурсы, assets и нативные библиотеки.
- Подготовлен декомпилированный Java source set.
- Проверены объявленные в манифесте компоненты.
- Подготовлены кандидат Gradle-конфигурации и GitHub Actions workflow.

## Текущий статус

- В candidate source set: 6433 Java-файла.
- Java-пакетов: 620.
- Android resource files: 1767.
- Assets: 22.
- Native libraries: 12.
- Компоненты приложения из манифеста: 34/34 имеют соответствующий файл.

## Блокеры

- Не подтверждены compile-time зависимости Joda Convert, Conscrypt, Bouncy Castle JSSE, Kotlin runtime/annotations и coroutine debug.
- 16 файлов содержат JADX ERROR.
- 52 файла содержат заглушки Method not decompiled.
- 578 файлов содержат JADX WARN.
- Сборка пока не подтверждена.

## Кандидат toolchain

- AGP 9.1.1
- Gradle 9.3.1
- JDK 17
- compileSdk 37
- minSdk 23
- targetSdk 37

## Следующий этап

1. Загрузить исходный bundle в репозиторий.
2. Проверить содержимое и структуру проекта после распаковки.
3. Запустить `:app:assembleDebug` через GitHub Actions.
4. Разбирать реальные ошибки компиляции, не угадывая версии зависимостей.
5. Получить воспроизводимый baseline APK до начала оптимизации.

Важно: декомпиляция восстанавливает Java-представление, а не оригинальные Kotlin-исходники, комментарии и исходную структуру Gradle.
