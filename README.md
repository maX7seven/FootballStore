# FootballStore

Учебное Android-приложение интернет-магазина футбольных мячей.

## Функции
- Каталог футбольных мячей с ценами и изображениями.
- Поиск по названию.
- Карточка товара с описанием.
- Избранное с сохранением в Room.
- Корзина и простое оформление заказа.
- Боковое меню и адаптация сетки под ориентацию экрана.

## Технологии
- Kotlin, Jetpack Compose, Material 3
- MVVM, Clean Architecture и UseCases
- Hilt (Dependency Injection)
- Retrofit 2 и Gson
- Room (SQLite)
- GitHub Actions

## Откуда берутся товары
Retrofit загружает JSON по адресу:

`https://raw.githubusercontent.com/maX7seven/FootballStore/main/catalog/football-balls.json`

Файл содержит массив `products`. У каждого товара есть поля `id`, `title`, `description`, `price` и `thumbnail`. Каталог содержит демонстрационные позиции футбольных мячей; цены используются для учебного примера.

## Структура проекта
- `data` — сетевые и локальные источники данных, маппинг и реализация репозитория.
- `domain` — модели, интерфейсы репозиториев и UseCases.
- `di` — настройка внедрения зависимостей.
- `presentation` — Compose UI и ViewModel.

## Проверка и сборка
В корне проекта выполните:
```bash
gradle :app:testDebugUnitTest
gradle :app:assembleDebug
```

GitHub Actions автоматически запускает тесты и сборку при push в `main`. После успешной сборки APK публикуется как artifact workflow.

## Сборка
Откройте проект в Android Studio, дождитесь синхронизации Gradle и запустите конфигурацию `app` на устройстве или эмуляторе. Для сборки требуется JDK 17.
