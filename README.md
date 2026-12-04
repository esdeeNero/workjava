# Java: путь к стажировке / Internship preparation

Учебный репозиторий подготовки к Java-отбору Т‑Банка. Здесь сохраняются собственные решения, промежуточные попытки и план занятий. / A learning repository with exercises, intermediate attempts and a study roadmap.

## Сейчас / Current status

**4 декабря 2026: базовые методы завершены. Трекер расходов начат. Следующий шаг — remainingBudget.**

**December 4, 2026: basic methods completed. Expense tracker started. Next: remainingBudget.**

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

Сначала введите положительный целочисленный бюджет, затем команды: 1 — добавить положительный расход, 2 — общая сумма, 3 — остаток и предупреждение о превышении, 0 — выход. Меню вынесено в printMenu. / Enter a positive integer budget; commands: 1 add expense, 2 show total, 3 show remaining budget, 0 exit.

Суммы в целых рублях. Пока нет хранения отдельных расходов и файлов; данные живут только до завершения программы. Нечисловой ввод и неположительный бюджет ещё не обрабатываются. / Whole-ruble amounts, session-only totals; individual records, files, nonnumeric input and budget validation are not implemented.

Следующий шаг — вынести расчёт остатка в remainingBudget, пока не реализовано. / Next: extract remainingBudget; not implemented yet.
