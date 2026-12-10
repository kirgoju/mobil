# Navigation App — список пользователей

В лабораторной работе №4 я сделал Android-приложение с двумя экранами. На первом отображается список пользователей, на втором — профиль выбранного пользователя. Цель работы — освоить переходы между экранами и передачу данных через аргументы навигации.

## Скриншоты

<p>
  <img src="screenshots/main_screen.png" width="240" alt="Список пользователей">
  <img src="screenshots/detail_screen.png" width="240" alt="Профиль пользователя">
</p>

## Как я сделал приложение

1. Создал модель `User` с идентификатором, именем, возрастом, городом и электронной почтой. В функции `getSampleUsers()` задал пять учебных пользователей.
2. Собрал экран списка `UserListScreen`. В `LazyColumn` функция `items()` выводит по одной карточке `UserCard` для каждого пользователя и использует его ID как ключ. При нажатии карточка передаёт ID через `onSelect`.
3. Настроил навигацию в `NavGraph`. Создал контроллер через `rememberNavController()` и указал в `NavHost` начальный маршрут `user_list`. Нажатие на пользователя с ID 2 вызывает `navigate("user_detail/2")`.
4. Для маршрута `user_detail/{userId}` объявил аргумент `userId` типа `Int` через `navArgument` и `NavType.IntType`. Полученный ID передаётся в `UserDetailScreen`. Экран находит пользователя в списке по ID и выводит его данные. Если такого ID нет, показывает сообщение «Пользователь не найден».
5. Добавил стрелку «Назад» на экране профиля. Она вызывает `popBackStack()`, убирает экран профиля из стека навигации и возвращает к списку. Для обоих экранов добавил `@Preview` в Android Studio.

## Технологии

Kotlin, Jetpack Compose, Material 3 и Navigation Compose.

## Запуск

Откройте эту папку в Android Studio, дождитесь синхронизации Gradle и нажмите **Run**.
Нужны Android SDK Platform 37 и Gradle JDK 25, как в работе №3.
Минимальная версия устройства — Android 7.0 (API 24).
Для сборки из PowerShell выполните `.\gradlew.bat :app:assembleDebug`.

После сборки APK появится в `app/build/outputs/apk/debug/app-debug.apk`.

## Структура

- [User.kt](app/src/main/java/com/example/navigation/data/User.kt) — модель и учебные данные.
- [UserCard.kt](app/src/main/java/com/example/navigation/components/UserCard.kt) — карточка пользователя.
- [Папка screens](app/src/main/java/com/example/navigation/screens) — список и детальный экран.
- [NavGraph.kt](app/src/main/java/com/example/navigation/navigation/NavGraph.kt) — маршруты и переходы.

## Проверка

На эмуляторе Pixel 6 с Android 14 проверил открытие профиля из списка и возврат назад.

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
