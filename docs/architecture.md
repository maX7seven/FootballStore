# Архитектура FootballStore

Приложение разделено на три основных слоя.

## Domain
Содержит модель `Product`, интерфейс `ProductRepository` и UseCases. Этот слой не зависит от Android UI и сетевых библиотек.

## Data
`ProductApi` получает JSON-каталог через Retrofit и Gson. `ProductRepositoryImpl` преобразует DTO в доменные модели. Room хранит избранные товары локально.

## Presentation
Jetpack Compose отображает каталог, карточку товара, избранное, корзину и оформление заказа. `CatalogViewModel` хранит состояние экрана и вызывает UseCases.

## Поток загрузки каталога
1. Экран создаёт `CatalogViewModel`.
2. ViewModel вызывает `GetProductsUseCase`.
3. UseCase обращается к интерфейсу репозитория.
4. Реализация репозитория получает JSON через Retrofit.
5. Gson преобразует JSON в DTO, mapper — DTO в `Product`.
6. UI получает обновлённое состояние через `StateFlow`.
