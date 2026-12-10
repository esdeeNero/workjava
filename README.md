# Java: путь к стажировке / Internship preparation

Учебный репозиторий подготовки к Java-отбору Т‑Банка. Здесь сохраняются собственные решения, промежуточные попытки и план занятий. / A learning repository with exercises, intermediate attempts and a study roadmap.

## Сейчас / Current status

**9 декабря 2026: базовые методы завершены. Трекер расходов начат. Команда 4 готова. printExpenses готов. Дальше — само удаление расхода.**

**December 9, 2026: basic methods completed. Expense tracker started. Expense listing implemented. printExpenses completed. Next: actual expense deletion.**

- [Циклы / Loops](forwhilebreakcont.java)
- [Массивы / Arrays](arrays.java)
- [Строки / Strings](string.java)
- [Методы / Methods](func.java)
- [План обучения / Roadmap](PLAN.md)
- [Журнал прогресса / Progress log](PROGRESS.md)

## Запуск / Run

Нужен установленный JDK. / Requires an installed JDK.

```sh
java forwhilebreakcont.java
```

Сейчас активна таблица умножения: введите n от 1 до 10. Остальные упражнения закомментированы. Для запуска другого упражнения закомментируйте текущий блок внутри main и раскомментируйте выбранный. / The active exercise prints a multiplication table; enter n from 1 to 10. Other exercises are commented out. Enable one block at a time inside main.

Промежуточные попытки сохранены как история обучения, а не как образцы идеального кода. / Intermediate attempts document learning and are not reference solutions.

## Массивы / Arrays

В `arrays.java` сохранены упражнения по массивам. Сейчас активна задача про расходы: введите n, затем n расходов, затем лимит. Вывод — количество дней выше лимита и сумма расходов за эти дни. / Array exercises are in `arrays.java`. The active exercise reads n, n daily expenses and a limit, then prints the count and total of expenses strictly above the limit.

```sh
java arrays.java
```

Для текущей формы `void main()` используем установленный JDK 27. Остальные блоки закомментированы. / Uses the installed JDK 27 for compact `void main()`. Other exercise blocks are commented out.

## Строки / Strings

`string.java`: сейчас активен подсчёт несовпадающих симметричных пар. Ввод — одно непустое слово, вывод — количество пар. / Active exercise: count mismatching mirrored character pairs in a nonempty word.

```sh
java string.java
```

## Методы / Methods

`func.java`: упражнения на параметры, return, строки и массивы. Сейчас активен sumAboveLimit: сумма расходов строго выше лимита. Остальные блоки закомментированы. / Method exercises; sumAboveLimit is active, other blocks are commented out.

```sh
java func.java
```

countEven вызывает isEven: для запуска этого упражнения нужно включить оба метода и его вызов. / To run countEven, enable both countEven and isEven, plus the call in main.

Базовые упражнения сохранены; сейчас все блоки в func.java закомментированы. / Basic exercises are preserved; all blocks in func.java are currently commented out.

## Трекер расходов / Expense tracker

[Main.java](Main.java) — первая консольная версия. / First console version.

```sh
java Main.java
```

Сначала введите целочисленный бюджет (при нуле и отрицательном ввод повторяется), затем команды: 1 — добавить положительный расход, 2 — общая сумма, 3 — остаток и предупреждение о превышении, 4 — список расходов, 0 — выход. Меню вынесено в printMenu. / Enter a positive integer budget; commands: 1 add expense, 2 show total, 3 show remaining budget, 4 list expenses, 0 exit.

Суммы в целых рублях. Отдельные расходы хранятся в массиве на 100 записей; при заполнении новый расход не меняет сумму. Данные живут только до завершения программы. Файлы и нечисловой ввод ещё не реализованы. / Up to 100 expenses are stored in memory; rejected additions do not affect totals. File persistence and nonnumeric input handling are not implemented.

remainingBudget считает остаток, readBudget проверяет ввод бюджета. Команда 4 показывает записанные расходы или сообщение о пустом списке. Следующий шаг — вынести вывод в printExpenses, пока не реализовано. / Budget calculation and input use separate methods; command 4 lists expenses. Next: extract printExpenses, not implemented yet.

Команда 4 теперь вызывает printExpenses и показывает расходы с номерами от 1. Команда 5 пока только проверяет номер и показывает выбранное значение — несмотря на название меню, удаления ещё нет. / Command 4 prints numbered expenses through printExpenses. Command 5 currently validates a selection and displays its value; actual deletion is not implemented.

## Сохранение / Saving

Команда 5 теперь удаляет выбранную запись через removeExpense и обновляет сумму. readInt проверяет целочисленный ввод во всех командах и при вводе бюджета. / Command 5 deletes a record and updates totals; readInt validates integer input.

Команда 6 сохраняет expenses.txt в рабочей папке: бюджет на первой строке, затем каждый расход с новой строки. Повторное сохранение перезаписывает файл. IOException обрабатывается сообщением, программа продолжает работу. / Command 6 writes budget and expenses to expenses.txt; subsequent saves overwrite it. I/O errors are reported without exiting.

expenses.txt и practice.txt исключены из Git как локальные данные. Загрузка ещё не реализована: после перезапуска данные нужно будет прочитать из файла. **Следующий шаг — загрузка.** / Local data files are ignored. Loading is not implemented yet and is the next task.

[Ревью кода от 9 декабря / Code review](REVIEW.md) — две подтверждённые ошибки: переполнение суммы и необработанный конец ввода. / Two confirmed issues: total overflow and unhandled EOF.

## Чтение файла: текущий этап / File reading checkpoint

10 декабря 2026: команда 7 вызывает loadExpenses, читает expenses.txt и выводит первое число как бюджет. Расходы из файла пока не читаются; money, sum, expenses и expenseCount в main не меняются. Неверный формат и пустой файл пока не обрабатываются. / December 10, 2026: command 7 reads and prints the saved budget only. In-memory state is not restored; malformed and empty files are not handled yet.

Следующее упражнение — прочитать оставшиеся расходы через fileScanner.hasNextInt() и пока только вывести их. / Next: read and print remaining expenses using fileScanner.hasNextInt().
