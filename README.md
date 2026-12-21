# FootballStore

Учебное Android-приложение интернет-магазина футбольных мячей.

## Назначение
Приложение демонстрирует каталог футбольных мячей, поиск, карточку товара, избранное и корзину. Данные каталога загружаются из REST API через Retrofit и Gson; локальные пользовательские данные хранятся в SQLite с помощью Room.

## Технологии
- Kotlin
- Jetpack Compose и Material 3
- Navigation Compose и ModalNavigationDrawer
- MVVM, Clean Architecture и UseCases
- Hilt (Dependency Injection)
- Retrofit 2 и Gson
- Room
- Git и GitHub

## Структура
- `data` — сетевые и локальные источники данных, реализации репозиториев
- `domain` — модели, интерфейсы репозиториев и UseCases
- `di` — модули внедрения зависимостей
- `presentation` — Compose UI, ViewModel и навигация

## Сборка
Откройте проект в Android Studio, дождитесь синхронизации Gradle и запустите конфигурацию `app` на устройстве или эмуляторе.

## Примечание
Проект создаётся поэтапно. Проверки сборки и запуска будут отмечаться только после фактического выполнения.
