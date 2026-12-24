# Трекер расходов / Expense tracker

Первая учебная консольная версия. Java, без сторонних библиотек. / First learning console release; Java without external dependencies.

## Запуск / Run

Используется установленный JDK 27: Main.java использует компактный void main(). / Uses JDK 27 and a compact main method.

Из корня репозитория / From repository root:

```sh
./expense-tracker/run.sh
```

Скрипт компилирует оба файла и выбирает папку проекта рабочей директорией. / Compiles both files and uses the project directory for runtime data.

## IntelliJ IDEA

Открой папку expense-tracker как отдельный проект, выбери JDK 27. Запускай конфигурацию Expense Tracker или main в Main.java. Рабочая директория должна быть expense-tracker. Локальные настройки .idea не публикуются. / Open this folder as a standalone project with JDK 27. Use Expense Tracker or run main; working directory must be this folder. Local IDE metadata is not published.

## Команды / Commands

| Команда | Действие / Action |
| --- | --- |
| 0 | Выход / Exit |
| 1 | Добавить положительный расход / Add positive expense |
| 2 | Общая сумма / Total |
| 3 | Остаток бюджета / Remaining budget |
| 4 | Нумерованный список / Numbered list |
| 5 | Удалить запись / Delete entry |
| 6 | Сохранить / Save |
| 7 | Загрузить / Load |

При запуске задаётся положительный бюджет. Загрузка командой 7 заменяет его сохранённым. / Enter a positive budget at startup; loading replaces it with the saved budget.

## Данные / Data

expenses.txt: первая строка — бюджет, остальные — положительные расходы, по одному числу на строку. До 100 расходов. Бюджет и отдельный расход — int, общая сумма и остаток — long. / Budget and individual expenses are int; totals and remainder use long.

Сохранение ручное и перезаписывает файл. Данные не отправляются в Git. При неудачной загрузке текущие данные остаются. EOF завершает программу с предупреждением без автоматического сохранения. / Saving is manual and overwrites the local file; failed loading preserves current state. EOF exits with a warning and no autosave.

Ограничения: только целые рубли; нет дат, категорий, автоматического сохранения или защиты от сбоя во время перезаписи файла. / Whole rubles only; no dates, categories, autosave or crash-safe file replacement.

Main.java — меню и методы; BudgetData.java — объект результата загрузки. / Main contains the menu and methods; BudgetData holds loaded data.

Итоговая проверка 10 декабря 2026: 27 сценариев пройдены, включая ввод, удаление, лимит, файлы, long и EOF. / Final verification: 27 scenarios passed on December 10, 2026.

## Отчёт за месяц / Monthly report

MainSecond.java — отдельная законченная консольная практика на массиве Expense. Вводится бюджет, количество расходов от 0 до 1000, затем сумма и описание каждого. Каждое значение вводится отдельной строкой, описание может содержать пробелы. / Standalone Expense-array report; enter each value on its own line.

```sh
cd expense-tracker
javac -encoding UTF-8 -d out HasAmount.java Expense.java Income.java MainSecond.java
java -cp out MainSecond
```

После расходов задаётся лимит (0 — показать все). Отчёт выводит список, общую сумму, остаток, превышение бюджета, самый дорогой расход и выборку строго выше лимита с её количеством и суммой. При одинаковой максимальной сумме выбирается первый. Общая сумма — long. Неверный ввод можно повторить; окончание ввода обрабатывается без стека ошибки. / Lists expenses, totals, balance and the first most expensive entry; validates input and handles EOF.

Это отчёт за один запуск: он не сохраняет данные. Для сохранения и загрузки используется основной Main.java. Expense хранит private-поля, проверяет сумму и описание в конструкторе и предоставляет геттеры. / Session-only report; use Main.java for persistence.

Массив и readExpense начаты учеником. Завершение отчёта, обработка ввода и крайних случаев добавлены с помощью ИИ; эти части ещё предстоит разобрать. / Learner started the array and readExpense; AI assisted with report completion and input handling, pending walkthrough.

HasAmount.java задаёт контракт int getAmount(); Expense реализует его через public getAmount(). Интерфейс не хранит сумму и не печатает её. / HasAmount declares the amount contract, implemented by Expense.

Income.java тоже реализует HasAmount. Перед бюджетом вводится положительная сумма дохода; пока она хранится отдельно и не меняет бюджет отчёта. Общий printAmount(HasAmount item) написан, но ещё не вызывается в main — это следующее упражнение. / Income implements the same interface; its input is separate from the report budget. Calling the common method from main remains the next exercise.
