# Итоговый проект — список задач с Room и Retrofit

Проект лабораторной работы №9 по программированию мобильных устройств.

<img src="screenshots/main_screen.png" width="240" alt="Главный экран">
<img src="screenshots/detail_screen.png" width="240" alt="Детальный экран">

## Что умеет приложение

- Список и детальный экран задачи.
- Добавление, отметка выполнения и удаление задач через Room.
- Импорт через Retrofit при запуске и по кнопке «Обновить». Сохранённые задачи доступны офлайн.

## Запуск

Откройте эту папку в Android Studio, дождитесь синхронизации Gradle и нажмите **Run**.
Нужны Android SDK Platform 37 и Gradle JDK 25, как в работе №3.
Минимальная версия устройства — Android 7.0 (API 24).
Для сборки из PowerShell выполните `.\gradlew.bat :app:assembleDebug`.

После сборки APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Структура

TaskNavGraph управляет переходами. TaskViewModel публикует состояние из Room, а TaskRepository связывает локальные данные и API.

## Защита

- [Презентация, 7 слайдов](PRESENTATION.pptx).
- [Сценарий выступления](DEFENSE.md).

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
