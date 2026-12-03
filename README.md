# InFocus Compose — практическая работа 5

Учебный проект по теме «Создание интерфейса для телефона и планшета»
(МДК.01.03 Разработка мобильных приложений).

Интерфейс на **Jetpack Compose** (Kotlin, Material Design 3): карточки
сообщений, список на `LazyColumn`, анимация разворачивания, светлая и тёмная
темы в стиле проекта InFocus (тёмно-синий + жёлтый).

## Что реализовано

1. Проект Android Studio с поддержкой Compose, Kotlin, минимальный API 31.
2. Текстовый элемент `Text` и компонуемая функция `Greeting` с `@Preview`.
3. Макет карточки: `Row`, `Column`, `Image`, модификаторы `size`, `clip`,
   `border`, `padding`.
4. Material Design 3: `ComposeTutorialTheme`, `Surface`, `colorScheme`,
   `typography`, `shapes`, предпросмотр тёмной темы.
5. Список `LazyColumn`, локальное состояние `remember` / `mutableStateOf`,
   анимация `animateColorAsState` и `animateContentSize`.
6. Оформление в теме InFocus: `Color.kt`, светлая и тёмная цветовые схемы.

## Как открыть

Откройте папку проекта в Android Studio (File → Open), дождитесь Gradle Sync
и нажмите Run (▶) на эмуляторе или устройстве. В панели Preview доступны
светлый и тёмный варианты интерфейса.

Отчёт по работе: `docs/Отчёт_ПЗ5.docx`.
