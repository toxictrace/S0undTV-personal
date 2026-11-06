# Известные проблемы декомпиляции

Статическая проверка 6 417 Java-файлов:

- 16 файлов содержат маркер `JADX ERROR`.
- 52 файла содержат `Method not decompiled` / заглушку `UnsupportedOperationException("Method not decompiled")`.
- 578 файлов содержат предупреждения `JADX WARN`.

Это количество файлов с маркерами, а не количество ошибок компиляции. Фактические ошибки можно установить только запуском Android Gradle Plugin и компилятора.

JADX 1.5.6 повторно запускался с `--export-gradle`. Полный проход до завершения экспорта не успел закончиться в лимит времени и выдавал ошибки отдельных decompiler passes (RegionMakerVisitor, MarkFinallyVisitor, type inference, StackOverflowError). Ресурсы и манифест успешно экспортированы отдельным быстрым запуском с `--no-src`.
