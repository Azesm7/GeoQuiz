# GeoQuiz — лабораторная работа №4

Приложение-тест по географии на Jetpack Compose: шесть вопросов с ответами «True / False», подсчёт правильных ответов и вывод результата во всплывающем сообщении.

## Задание

1. Разработать приложение тест **GeoQuiz**.
2. Сделать невидимыми кнопки ответов «True» и «False» после того, как пользователь ответит на текущий вопрос.
3. Заблокировать и сделать невидимой кнопку **Next** после того, как пользователь ответит на последний вопрос.
4. Реализовать подсчёт правильных ответов, чтобы результат появлялся после последнего вопроса на всплывающей панели.

## Вопросы теста

| № | Вопрос | Ответ |
|---|--------|-------|
| 1 | Canberra is the capital of Australia. | true |
| 2 | The Pacific Ocean is larger than the Atlantic Ocean. | true |
| 3 | The Suez Canal connects the Red Sea and the Indian Ocean. | false |
| 4 | The source of the Nile River is in Egypt. | false |
| 5 | The Amazon River is the longest river in the Americas. | true |
| 6 | Lake Baikal is the world's oldest and deepest freshwater lake. | true |

## Что реализовано

- Вопросы и правильные ответы вынесены в `QuizQuestion.kt`.
- Вся логика теста — в неизменяемом классе состояния `QuizGame`:
  - после ответа `showAnswerButtons = false` — кнопки TRUE/FALSE исчезают;
  - на последнем вопросе после ответа `finished = true`, `showNextButton = false` — кнопка NEXT скрывается и заблокирована;
  - счётчик правильных ответов увеличивается только за верный ответ.
- Интерфейс: заголовок **GeoQuiz**, номер вопроса, текст вопроса, кнопки TRUE/FALSE, кнопка NEXT.
- После каждого ответа показывается Toast «Правильно!» / «Неправильно!».
- После последнего вопроса выводится Toast с результатом «Тест завершён! Правильных ответов: X из 6» и карточка с итогом и кнопкой «Пройти ещё раз».
- Логика покрыта тестами `QuizGameTest` (6 тестов).

## Структура

- `app/src/main/java/com/example/geoquiz/QuizQuestion.kt` — модель вопроса и список вопросов.
- `app/src/main/java/com/example/geoquiz/QuizGame.kt` — состояние и правила игры.
- `app/src/main/java/com/example/geoquiz/MainActivity.kt` — пользовательский интерфейс.
- `app/src/test/java/com/example/geoquiz/QuizGameTest.kt` — модульные тесты.

## Технологии

Kotlin 2.2.10, Jetpack Compose (BOM 2026.02.01), Material 3, Gradle 9.6.0, AGP 9.4.1, `compileSdk = 37`, `minSdk = 27`.

## Запуск и проверка

```bash
./gradlew testDebugUnitTest assembleDebug
```

APK: `app/build/outputs/apk/debug/app-debug.apk`.

## История коммитов

- `Start project` — стартовый шаблон Empty Activity.
- `Добавлены вопросы теста GeoQuiz` — `QuizQuestion.kt`.
- `Добавлена логика теста и подсчёта правильных ответов` — `QuizGame.kt`.
- `Добавлены модульные тесты логики GeoQuiz` — `QuizGameTest.kt`.
- `Создан интерфейс теста GeoQuiz` — `MainActivity.kt`.
- `Обновлён README` — описание проекта.
