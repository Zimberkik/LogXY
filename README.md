# LogXY

> Калькулятор-тренажёр по логарифмам и степеням.

Две вкладки: **«поиск»** — какая степень даёт нужное число (максимум показателя 16 для чисел до 5 знаков), и **«визуализация»** — наглядно, что такое логарифм по основанию.

## Что делает

- **Вкладка «Поиск»** — вводишь число и основание, приложение ищет показатель степени.
- **Вкладка «Визуализация»** — показывает, как растёт степень и где находится логарифм.
- Ограничение показателя — 16, числа — до 5 знаков (чтобы не уходить в бесконечность).

## Скачать

**[LogXY 1.0 →](https://github.com/Zimberkik/LogXY/releases/latest)**

Файл: `LogXY-1.0.apk` (debug-подпись).

## Установка

1. Разрешить установку из неизвестных источников.
2. Открыть APK и установить.

## Сборка

```powershell
$env:ANDROID_HOME = 'C:\Users\NAVI\AppData\Local\Android\Sdk'
.\gradlew.bat assembleDebug
```

APK: `app\build\outputs\apk\debug\app-debug.apk`.

> AGP не любит кириллицу в пути проекта — если сборка ругается, скопируй проект в ASCII-папку или добавь `android.overridePathCheck=true` в `gradle.properties`.

## Требования

- Android 8.0+ (minSdk 26)
- Gradle 9.6.0 (wrapper), AGP 9.5.2, JDK 25, SDK platform 37

## Структура

| Путь | Что это |
|---|---|
| `app\src\main\java\com\zimberkik\logxy\MainActivity.java` | вся логика: вкладки, ввод, расчёт |
| `app\src\main\res\layout\activity_main.xml` | интерфейс |
| `app\src\main\res\...` | иконки, темы, цвета |
| `gradle\libs.versions.toml` | версии AGP и библиотек |
| `bin\LogXY-1.0.apk` | готовый APK |

## Лицензия

MIT — делай что хочешь, только сохрани копирайт. См. [LICENSE](LICENSE).

---

Часть коллекции **ZimSoft** → [все проекты](https://github.com/Zimberkik)
