# To-Do List — задачи из сети

Проект лабораторной работы №7 по программированию мобильных устройств.

<img src="screenshots/main_screen.png" width="240" alt="Список задач">

## Что умеет приложение

- Добавление локальных задач через диалог, отметка выполнения и удаление.
- Импорт из JSONPlaceholder при запуске и по кнопке «Обновить».
- Просмотр сохранённых в Room задач без подключения к сети.
- Индикатор загрузки и Snackbar при ошибке.

## Запуск

Откройте эту папку в Android Studio, дождитесь синхронизации Gradle и нажмите **Run**.
Нужны Android SDK Platform 37 и Gradle JDK 25, как в работе №3.
Минимальная версия устройства — Android 7.0 (API 24).
Для сборки из PowerShell выполните `.\gradlew.bat :app:assembleDebug`.

После сборки APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Структура

TaskDTO и ApiService описывают сетевой ответ. RetrofitClient настраивает OkHttp и kotlinx.serialization. TaskRepository записывает данные в Room, а TaskViewModel управляет состоянием UI.

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
