# Java: учебная практика / Java learning

Здесь мои задачи, первый проект и план подготовки. Учусь с ИИ-наставником: пишу попытки, разбираю ошибки и проверяю результат. / Exercises, a first project and a study roadmap; learner-written practice with AI guidance.

## Сейчас / Current status

Практика с массивом Expense завершена отчётом по месячному бюджету. Дальше — разобрать готовый отчёт и самостоятельно изменить одну функцию. / Expense-array monthly report completed; next: understand it and make an independent change.

| Папка или файл | Что внутри / Contents |
| --- | --- |
| [url_shortener](url_shortener/) | Консольный сокращатель: коды, переходы, поиск и статистика / URL shortener with lookup and statistics |
| [expense-tracker](expense-tracker/) | Отдельный проект для IntelliJ: бюджет, расходы, удаление, сохранение и загрузка / Standalone console project |
| [forwhilebreakcont.java](forwhilebreakcont.java) | Условия и циклы / Conditions and loops |
| [arrays.java](arrays.java) | Массивы / Arrays |
| [string.java](string.java) | Строки / Strings |
| [func.java](func.java) | Методы / Methods |
| [PLAN.md](PLAN.md) | План обучения / Roadmap |
| [PROGRESS.md](PROGRESS.md) | История занятий / Progress log |
| [REVIEW.md](REVIEW.md) | Ревью и статус исправлений / Review and resolution status |

## Запуск проекта / Run project

Требуется JDK 27. / Requires JDK 27.

```sh
./expense-tracker/run.sh
```

Для IntelliJ открой папку expense-tracker как отдельный проект. Подробности и формат данных — в [инструкции](expense-tracker/README.md). / Open expense-tracker as a standalone IntelliJ project; see its README.

Упражнения запускаются отдельно, например java arrays.java. Многие блоки закомментированы: включать один выбранный блок и необходимые методы. Промежуточные попытки сохранены для истории. / Exercises run individually; enable one exercise and its required methods. Intermediate attempts are preserved.

Локальные данные expenses.txt, результаты компиляции и настройки IDE исключены из Git. / Local data, build output and IDE metadata are ignored.

## Практика ООП / OOP practice

Expense.java и MainSecond.java — отдельный отчёт: массив расходов, сумма, остаток бюджета и самый дорогой расход. Основной трекер с файлами запускается отдельно. Инструкция — в [README проекта](expense-tracker/README.md). / Separate OOP report; main tracker retains file persistence.

Отчёт завершён с помощью ИИ; самостоятельное освоение добавленных частей ещё проверяем. / AI-assisted completion; understanding is still being assessed.
