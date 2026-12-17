# To-Do List — локальный список задач

Проект лабораторной работы №6 по программированию мобильных устройств.

<img src="screenshots/main_screen.png" width="240" alt="Список задач">

## Что умеет приложение

- Добавление задачи через диалог и отображение списка с датами добавления.
- Переключение статуса флажком.
- Удаление кнопкой или свайпом влево.

## Запуск

Откройте эту папку в Android Studio, дождитесь синхронизации Gradle и нажмите **Run**.
Нужны Android SDK Platform 37 и Gradle JDK 25, как в работе №3.
Минимальная версия устройства — Android 7.0 (API 24).
Для сборки из PowerShell выполните `.\gradlew.bat :app:assembleDebug`.

После сборки APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Структура

Task, TaskDao и AppDatabase описывают БД. TaskRepository передаёт данные в TaskViewModel. TaskListScreen отображает их через LazyColumn.

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
