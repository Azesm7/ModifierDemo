# ModifierDemo — лабораторная работа №2 (часть 1): модификаторы Compose

Учебное приложение, демонстрирующее основные модификаторы Jetpack Compose. Каждый шаг разработки зафиксирован отдельным коммитом, чтобы можно было переключаться между коммитами и смотреть, как менялся интерфейс.

## Задание

Создать проект **ModifierDemo** и выполнить в нём действия по теме «Modifiers»: изучить модификаторы размеров, фона, отступов, рамок, обрезки, трансформаций, кликов и веса. После каждого действия сделать коммит.

## Что реализовано

Экран `MainScreen` — прокручиваемый `LazyColumn` из карточек `DemoCard` с шестью демонстрациями:

| № | Файл | Модификаторы | Что показывает |
|---|------|--------------|----------------|
| 1 | `demos/SizeBackgroundDemo.kt` | `size`, `background` | квадрат 120 dp с синим фоном |
| 2 | `demos/PaddingOrderDemo.kt` | `background`, `padding` | порядок модификаторов: `background → padding` закрашивает отступ, `padding → background` — нет |
| 3 | `demos/BorderClipDemo.kt` | `clip`, `border` | скруглённый прямоугольник (`RoundedCornerShape(24.dp)`) и круг (`CircleShape`) с рамками |
| 4 | `demos/TransformModifiersDemo.kt` | `rotate`, `scale`, `offset` | поворот на 25°, масштаб 1.25, смещение по X/Y |
| 5 | `demos/AlphaClickableDemo.kt` | `alpha`, `clickable` | счётчик нажатий на квадрат и переключение прозрачности 1f / 0.35f |
| 6 | `demos/FillAndWeightDemo.kt` | `fillMaxWidth`, `fillMaxHeight`, `weight` | полоса на всю ширину и строка из трёх блоков с весом 1 : 2 : 1 |

- `DemoCard.kt` — общий компонент карточки с заголовком, описанием и содержимым.
- `MainActivity.kt` — `ScreenSetup`, `MainScreen` и `MainScreenPreview`.
- Каждая демонстрация вынесена в отдельный файл и отдельный коммит.

## Как переключаться между коммитами

```bash
git log --oneline                 # список коммитов
git checkout <хэш_коммита>        # перейти к нужному состоянию (detached HEAD)
git checkout main                 # вернуться к последней версии
```

## Технологии

Kotlin 2.2.10, Jetpack Compose (BOM 2026.02.01), Material 3, Gradle 9.6.0, AGP 9.4.1, `compileSdk = 37`, `minSdk = 27`.

```bash
./gradlew assembleDebug
```

## История коммитов

- `Start project` — стартовый шаблон Empty Activity.
- `Добавлен общий компонент DemoCard...` — каркас карточек.
- `Добавлен SizeBackgroundDemo...`.
- `Добавлен PaddingOrderDemo...`.
- `Добавлен BorderClipDemo...`.
- `Добавлен TransformModifiersDemo...`.
- `Добавлен AlphaClickableDemo...`.
- `Добавлен FillAndWeightDemo...`.
- `Создан итоговый экран MainScreen...`.
- `Обновлён README`.
