# Navigation App — список пользователей

Проект лабораторной работы №4 по программированию мобильных устройств.

<img src="screenshots/main_screen.png" width="240" alt="Главный экран">
<img src="screenshots/detail_screen.png" width="240" alt="Детальный экран">

## Что умеет приложение

- Список пользователей в LazyColumn.
- Детальный экран с именем, возрастом, городом и email.
- Возврат кнопкой в верхней панели или системной кнопкой.

## Запуск

Откройте эту папку в Android Studio, дождитесь синхронизации Gradle и нажмите **Run**.
Нужны Android SDK Platform 37 и Gradle JDK 25, как в работе №3.
Минимальная версия устройства — Android 7.0 (API 24).
Для сборки из PowerShell выполните `.\gradlew.bat :app:assembleDebug`.

После сборки APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Структура

NavGraph задаёт маршруты, а UserListScreen и UserDetailScreen отвечают за интерфейс. User.kt содержит модель и учебные данные.

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
