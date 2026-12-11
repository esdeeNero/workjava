# Сокращатель ссылок / URL shortener

Второй учебный проект, начат с Claude и продолжается в общей программе Java. / Second learning project, started with Claude and continued within the Java roadmap.

## Сейчас работает / Implemented

- Повторяющееся меню, выход и сообщение о неизвестной команде.
- Хранение до 100 ссылок в параллельных массивах urls, codes, clicks.
- Добавление ссылки и код из порядкового номера: a1, a2 и т.д.
- Статистика: исходная строка, код и счётчик переходов; пустой список обрабатывается.
- Проверка целочисленного ввода команд.

Implemented: menu, bounded in-memory storage, sequential codes, list/statistics and integer-input validation.

Команда 2 пока показывает «Пока не реализовано». Поэтому счётчики переходов остаются нулевыми. Это консольная модель: коды не являются опубликованными короткими URL. Веб-сервера, проверки URL, файлов, кэша и базы данных пока нет. EOF выбрасывает исключение без обработки в main. / Code lookup is not implemented; click counts stay zero. No live short URLs, server, URL validation, persistence, cache or database yet. EOF is not caught in main.

## Запуск / Run

JDK 27; из корня репозитория / from repository root:

```sh
java url_shortener/UrlShortener.java
```

Команды: 1 — добавить, 2 — поиск (заглушка), 3 — статистика, 0 — выход. Данные не сохраняются после завершения. / Commands: add, lookup placeholder, statistics, exit. Session-only data.

## Этапы / Roadmap

- [x] Консольное меню, массивы, добавление и статистика / Menu, arrays, adding and listing.
- [ ] Найти код перебором, увеличить clicks и вывести исходную ссылку / Lookup, increment count and print URL.
- [ ] Генерация кодов через перевод порядкового номера в буквы и цифры, затем случайные коды с проверкой уникальности / Encoded sequential keys, then random unique keys.
- [ ] Валидация ввода, обработка EOF, сохранение и загрузка / Validation and persistence.
- [ ] Класс Link с url, code, clicks; массив объектов / Link objects.
- [ ] ArrayList и HashMap: хранение и индекс по коду, сравнение с перебором / Collections and indexed lookup.
- [ ] Позже: Spring Boot, HTTP-редирект и SQL / Later: web backend and database.

HashMap — прежде всего индекс для поиска по коду. Сам по себе он не делает приложение кэшем: настоящий кэш отдельно потребует правил хранения, обновления и вытеснения. / A HashMap lookup index alone is not a cache; cache behavior needs its own lifecycle policy.

Проект развивается небольшими заданиями; готовые решения без просьбы не выдаются. Основная подготовка и алгоритмическая практика остаются в приоритете. / Incremental learner-led tasks alongside exam preparation.
