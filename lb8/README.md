# PWA To-Do List — прогрессивное веб-приложение

Проект лабораторной работы №8 по программированию мобильных устройств.

<img src="screenshots/browser_screen.png" width="240" alt="PWA в браузере">
<img src="screenshots/main_screen.png" width="240" alt="Android-версия Capacitor">

## Что умеет приложение

- Добавление, отметка, удаление и фильтрация задач.
- Сохранение списка в localStorage.
- Установка PWA и офлайн-запуск после кеширования ресурсов.

## Запуск

В каталоге проекта выполните:

```sh
npm ci
npm start
```

Откройте http://localhost:3000. Для установки PWA откройте меню браузера.
Для Android выполните:

```sh
npm run android:sync
npm run android:open
```

Каталог android создан через Capacitor. Для сборки установите
Android SDK Platform 34 и выберите JDK 17 для Gradle. В Android Studio
выберите **Build APK(s)**. Затем установите полученный debug APK на устройство
или запустите приложение через **Run**.

После сборки APK появится в `android/app/build/outputs/apk/debug/app-debug.apk`.

## Структура

- `www/index.html` — разметка экрана.
- `www/css/style.css` — оформление.
- `www/js/app.js` — операции над задачами и хранение в localStorage.
- `www/manifest.json` и `www/sw.js` — установка и кеширование PWA.
- `capacitor.config.json` и `android/` — упаковка веб-приложения для Android.

## Автор

Ковальчук Никита Алексеевич, группа ПИН-б-о-24-2, 3 курс.
