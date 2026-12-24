# Журнал / Progress log

## 2026-11-30

Завершён базовый блок циклов. / Completed basic loops.

Отработаны / Practiced:
- Прямоугольник, обычный и обратный треугольники, таблица умножения / Star shapes and multiplication table.
- Сумма до отрицательного числа и первый кратный 7: break / Early exit with break.
- Пропуск отрицательных: continue / Skipping negatives.
- Количество и сумма положительных / Positive count and sum.
- Максимальное чётное и минимальное положительное с found / Conditional extrema using a found flag.
- Самая длинная серия положительных / Longest positive streak.

Продолжать закреплять / Reinforce: расположение действий до/внутри/после цикла; счётчик и значение; границы; формат вывода; особые случаи. Несколько задач потребовали подсказок. / Statement placement, counters vs values, boundaries, output and edge cases. Several tasks required hints.

На момент завершения блока активна таблица умножения. Затем начаты массивы (см. запись ниже). / Multiplication table was active when the loop block ended; arrays started afterwards (see below).

## 2026-11-27 — 2026-11-28

Условия, чтение n чисел, сумма, минимум и максимум, цифры числа, делимость, простота и первые вложенные циклы. / Conditions, input sequences, accumulators, extrema, digits, divisibility, primes and first nested loops.

История кода сохраняет в том числе промежуточные попытки. / Code history includes intermediate attempts.

## 2026-11-30 — Массивы / Arrays

Отработаны индексы, создание int[], заполнение через Scanner, Arrays.toString, увеличение элементов на 1 и обратный вывод без изменения массива. / Practiced indexing, creation, Scanner input, printing, incrementing elements and reverse traversal without modifying the array.

При обратном обходе понадобился разбор синтаксиса цикла. / Reverse traversal required syntax guidance.

**Остановились: замена отрицательных элементов нулями. Задача ещё не решена; незаконченная попытка сохранена в arrays.java.** / **Paused at replacing negative elements with zeros. Not completed; the unfinished attempt is preserved in arrays.java.**

На следующем занятии: закончить эту задачу, затем продолжить упражнения по массивам. / Next session: finish this exercise, then continue array practice.

## 2026-12-01 — Массивы, продолжаем / Arrays continued

Готово: замена отрицательных нулями; индекс первого и последнего отрицательного; индекс первого максимума; обмен первого и последнего через temp. / Completed: replacing negatives, finding first/last negative indexes, first maximum index and swapping endpoints.

Разобрали: индекс — номер ячейки, numbers[index] — значение; temp хранит копию; ввод сначала заканчиваем, потом обрабатываем массив. / Reviewed indexes vs values, temporary copies and input/processing order.

**Пауза: обмен минимума и максимума. В arrays.java сохранена незаконченная попытка, не готовое решение.** / **Paused: swapping minimum and maximum. The active attempt is unfinished.**

Дальше: сравнивать numbers[d], сначала найти оба индекса без изменения массива. Вывести индексы для проверки. Потом отдельно добавить обмен через temp. Готовый код заранее не давать — сначала подсказка. / Next: compare values, find both indexes without modifying the array, check indexes, then add a separate swap. Prefer hints over full solutions.

Задания подписаны комментариями простым языком; старые попытки не исправлялись. / Exercises now have plain-language labels; attempts were preserved.

## 2026-12-01 — Базовые массивы завершены / Basic arrays completed

Обмен минимума и максимума, разворот массива, подсчёт равных соседей, проверка неубывания и расходы выше лимита. / Practiced extrema swaps, in-place reversal, equal neighbors, nondecreasing order and expenses above a limit.

В последней задаче исправлен порядок ввода: n → расходы → limit. / Corrected input order in the final exercise: n → expenses → limit.

Второе различное максимальное пропущено по просьбе ученика; задача про среднее заменена самостоятельной про лимит. / Second distinct maximum was skipped at the learner's request; the average exercise was replaced by the limit exercise.

Это завершение базового блока, не обещание полного освоения. Продолжаем закреплять порядок ввода, границы циклов и размещение действий. / Basic coverage completed; input order, loop bounds and statement placement still need reinforcement.

Дальше — строки и методы. Предыдущая запись о незавершённом обмене больше не актуальна. / Next: strings and methods. The earlier unfinished-swap checkpoint is superseded.

## 2026-12-02 — Строки / Strings

Пройдено: length(), charAt(), первый/последний символ, обход строки, подсчёт a, обратный вывод, палиндром и количество гласных. / Practiced length, character access, traversal, counting, reverse output, palindrome and vowels.

Закреплять границы обратного цикла и меняющиеся индексы сравниваемых символов. / Reinforce reverse-loop bounds and moving character indexes.

Дальше: количество соседних одинаковых символов. Задача ещё не решена. Методы впереди. / Next: count equal adjacent characters; not completed. Methods remain ahead.

Подписи заданий — короткие строки через //. Подсказки без готового решения, если его не просили. / Short comment labels and hints without unsolicited solutions.

## 2026-12-02 — Строки, продолжение / Strings continued

Готово: равные соседи, индекс первой a, replace, equals, startsWith, contains, substring, удаление краёв слова, equalsIgnoreCase, самая длинная серия одинаковых символов. / Completed adjacent-pair counting, first-a index, basic String methods, slicing and longest equal-character streak.

Закреплять: индекс и символ — разные вещи; следующий индекс i + 1; границы substring; при разрыве серии сбрасываем current и обновляем best внутри цикла. / Reinforce indexes vs characters, neighbor bounds, substring boundaries and streak bookkeeping.

**Пауза: последняя проверочная по строкам — количество несовпадающих симметричных пар. Ещё не решена.** / **Paused before the final strings exercise: count mismatching symmetric pairs. Not solved yet.**

Условие: непустое слово из маленьких английских букв, длина 1–100. Сравнить первую букву с последней и так до середины; каждую пару считать один раз. Примеры: abba → 0, abca → 1, abcd → 2, a → 0. / Compare mirrored characters, counting each pair once; ignore the center character.

После проверки — собственные методы и позже консольный трекер расходов. На прямые вопросы отвечать кратко, не выдавать готовый код без просьбы. / Next: custom methods, then a console expense tracker. Keep hints focused; no unsolicited solutions.

## 2026-12-03 — Методы / Methods

Завершена последняя задача по строкам: несовпадающие симметричные пары. / Completed the final basic strings exercise: mismatching symmetric pairs.

Начаты собственные методы: параметры, возвращаемое значение, return, вызов из main. Решены multiply и max. / Started custom methods: parameters, return values and calls from main; multiply and max completed.

Дальше: isEven, возвращающий boolean. Проверки: 6 → true, 7 → false, 0 → true, -4 → true. Решение ещё не написано. / Next: isEven returning boolean; not implemented yet.

Можно присылать только активные фрагменты кода. Не считать отсутствующие скобки в отрывке ошибкой без уточнения контекста. / Active snippets are sufficient; clarify context before treating omitted braces as errors.

## 2026-12-03 — Методы, продолжение / Methods continued

Решены isEven, sumDigit, countLetter, sumArray, countPositive, containsNumber, палиндром через флаг и ранний return, firstNegativeIndex и isSorted. / Completed parity, digit sum, character count, array sum, positive count, membership, palindrome, first negative index and sorted-order checks.

Закреплять: локальный накопитель внутри метода; тип возвращаемого значения; индекс и элемент; ранний return только когда решение уже известно; успешный итог проверки всех пар — после цикла. / Reinforce local accumulators, return types, indexes vs values and early-return placement.

**Дальше: countEven(int[] a), внутри вызвать isEven для каждого элемента. Ещё не решено.** Примеры: {3,-2,7,0,4} → 3; {1,3,5} → 0; {} → 0. / **Next: countEven calling isEven for each array element; not implemented.**

После этого — самостоятельная проверка методов, затем консольный трекер расходов и классы. Сейчас в func.java всё закомментировано. / Then independent method practice, a console expense tracker and classes. All method blocks are currently commented out.

## 2026-12-04 — Базовые методы завершены / Basic methods completed

Решены countEven с вызовом isEven и самостоятельная sumAboveLimit. / Completed countEven calling isEven and independent sumAboveLimit.

Текущий активный пример в func.java — sumAboveLimit. Базовый блок завершён; самостоятельность и пройденные приёмы продолжаем проверять в новых задачах. / Active example: sumAboveLimit. Basic coverage completed; reinforce skills through new problems.

**Дальше — начать консольный трекер расходов. Проект пока не написан.** Ученик реализует его по шагам, без готового решения заранее. / **Next: begin the console expense tracker. Not implemented yet.** The learner writes it incrementally with focused hints.

## 2026-12-04 — Трекер расходов / Expense tracker

В Main.java готовы: повторяющееся меню, выход, неизвестная команда, положительные расходы, общая сумма, бюджет, остаток и предупреждение о превышении. Меню вынесено в void printMenu(). / Implemented menu, exit, command handling, expense accumulation, budget remainder and overspending warning; printMenu extracted.

Разобрали: чтение команды внутри цикла; сумма хранится до цикла; последний расход отличается от общей суммы; void печатает без return значения. / Reviewed repeated input, persistent totals, latest vs total expenses and void methods.

**Следующее задание: remainingBudget принимает два int (бюджет и сумму), возвращает разницу. Вызвать в команде 3. Пока не реализовано.** / **Next: remainingBudget returns budget minus total; call it in command 3. Not implemented.**

## 2026-12-04 — Ввод бюджета и хранение расходов / Budget input and storage

Готовы remainingBudget и readBudget с повторным вводом неположительного бюджета. Добавлен массив на 100 расходов и expenseCount. Принимаются только положительные расходы при наличии места; запись, счётчик и сумма обновляются вместе. / Implemented budget methods and storage for 100 expenses with consistent validation and totals.

Проверены повторный ввод бюджета, сумма и остаток, отклонение неположительных расходов и отказ на 101-й записи без изменения суммы. / Verified budget retries, totals, remainder, invalid expenses and capacity rejection.

**Дальше — команда 4: показать сохранённые расходы. Пока не реализована.** Если expenseCount == 0 — «Расходов пока нет», иначе пройти до expenseCount и вывести записи. Затем вынести вывод в отдельный метод. / **Next: command 4 to list expenses, not implemented.** Handle an empty list, print only populated entries, then extract a method.

## 2026-12-05 — Список расходов / Expense list

Добавлена команда 4: пустой список и вывод только expenseCount записей. Исправлена лишняя скобка перед обработкой неизвестной команды. / Added command 4 and fixed an extra brace before the unknown-command branch.

Проверены пустой список, два сохранённых расхода, неизвестная команда, сумма, остаток и выход. / Verified empty and populated lists, unknown command, totals, remainder and exit.

**Дальше: вынести список в void printExpenses(int[] expenses, int expenseCount). Пока не реализовано.** В команде 4 оставить вызов, проверку пустоты и цикл перенести в метод. / **Next: extract printExpenses; not implemented.**

## 2026-12-06 — Нумерация и выбор расхода / Numbered expense selection

Вывод вынесен в printExpenses, добавлены номера с единицы через printf. Команда 5 обрабатывает пустой список и неверный номер, для верного номера показывает expenses[number - 1]. / Extracted printExpenses, added printf numbering and validated selection in command 5.

**Пауза: само удаление пока не реализовано.** В блоке правильного номера вычесть удаляемое значение из sum до сдвига, сдвинуть следующие записи влево, уменьшить expenseCount и обнулить освободившуюся ячейку. / **Paused before actual deletion:** subtract the selected expense, shift remaining entries left, decrement count and clear the unused slot.

Начать с вычитания и сдвига, ученик пишет сам. Не подменять задание готовым кодом. / Start with subtraction and shifting; learner writes the code with hints.

Проверены пустой список, нумерация, неверный и верный выбор; сумма после выбора не меняется. / Verified empty list, numbering, invalid/valid selection and unchanged total.

## 2026-12-09 — Удаление, ввод и сохранение / Deletion, input and saving

Готово: удаление через removeExpense с возвратом нового счётчика; readInt через hasNextInt и next; readBudget использует readInt; команда 6 вызывает saveExpenses с try/catch IOException. / Implemented extracted deletion, safe integer input and file saving.

Формат expenses.txt: положительный бюджет первой строкой, затем расходы. Повторная запись заменяет файл. Локальные данные исключены из Git. / File format: budget then expenses, one integer per line; overwrite on save. Local data ignored by Git.

Проверены неверный ввод, удаление, сумма и повторное сохранение в изолированной временной папке. / Verified invalid input, deletion, totals and repeated saving in an isolated temporary directory.

**Дальше — чтение из файла. Загрузка пока не написана.** Начать с небольшого упражнения, затем подключить восстановление бюджета, массива, счётчика и суммы. / **Next: file reading; loading not implemented.** Start small, then restore budget, expenses, count and total.

## 2026-12-09 — Ревью / Review

Результаты в REVIEW.md: воспроизведены переполнение int и исключение при EOF. Основной сценарий и обработка ошибки записи проверены во временной папке. Код не изменён; исправления предстоит разобрать отдельно. / See REVIEW.md for confirmed overflow and EOF issues. Normal flow and I/O-error recovery checked in isolation; code unchanged.

## 2026-12-10 — Начало чтения файла / File reading started

Добавлены loadExpenses и команда 7. Files.readString получает текст, отдельный Scanner читает первое число в loadBudget и выводит его. IOException обрабатывается. / Added file reading and command 7; a Scanner over the file text reads and prints the budget.

Проверены корректное чтение бюджета и отсутствие файла во временной папке. Текущее состояние трекера не изменяется. Пустой и повреждённый файл ещё не защищены. / Checked valid budget reading and missing-file handling in isolation. No state restoration or malformed-file validation yet.

**Дальше: после бюджета while(fileScanner.hasNextInt()), читать и выводить очередной расход. Этот шаг пока не реализован.** / **Next: read and print remaining expenses in a hasNextInt loop; not implemented.**

## 2026-12-10 — Первая версия завершена / First release completed

Реализованы полная загрузка через BudgetData, проверка содержимого файла с сохранением текущих данных при отказе, long для общей суммы и остатка, EOF через исключение и catch в main. / Implemented complete loading, file validation, long totals and graceful EOF handling.

Итоговая проверка: 27 сценариев пройдены. Проект перенесён в expense-tracker/ с отдельными инструкцией, скриптом запуска и конфигурацией IntelliJ. Пользовательские данные перенесены в ту же папку и исключены из Git. / Passed 27 scenarios; moved the app and ignored local data into a standalone project directory.

**Дальше — ООП: классы, объекты, поля и конструкторы.** BudgetData — уже знакомый пример класса. / **Next: OOP fundamentals; BudgetData is the first example.**

## 2026-12-11 — ООП и второй проект / OOP and second project

Expense и MainSecond: создание двух объектов с вводом, конструктор и this, printInfo/isAboveLimit, private, геттеры, сумма и сравнение. Следующее упражнение — отклонение неположительной суммы в конструкторе, пока не сделано. / Practiced objects, constructors and encapsulation; constructor validation pending.

С Claude начат url_shortener/UrlShortener.java: меню, 100 ссылок в массивах, коды a1/a2, статистика. Команда 2 — заглушка, переходы ещё не считаются. Дальше реализовать поиск по коду. / Started with Claude; code lookup remains a placeholder.

Упражнения сохранены без реализации следующих заданий за ученика. / Saved learner code without implementing the next tasks.

## 2026-12-14 — Проверка конструктора / Constructor validation

Expense проверяет amount <= 0 до записи полей и выбрасывает IllegalArgumentException. MainSecond перехватывает ошибку вокруг создания объектов и выводит getMessage(). / Constructor validates before assignment; caller handles errors.

Проверены 7 сценариев main: первый/второй дороже, равенство, нулевые и отрицательные суммы для каждого объекта. Отдельно проверены геттеры, независимость объектов, границы isAboveLimit и отклонение конструктором. / Seven execution scenarios plus targeted object checks passed.

Конструктор не должен сам подавлять ошибку: иначе получится неправильно заполненный объект. / Do not suppress constructor validation failures inside the constructor.

Дальше: проверка description на null, пустую строку и пробелы, затем инкапсуляция. Пока это не реализовано. Учебный MainSecond всё ещё складывает два int без защиты переполнения; это не относится к исправленной long-сумме основного трекера. / Next: description validation. MainSecond int addition still has an overflow limitation; the main tracker uses long.

## 2026-12-15 — Повторение ООП и описание / OOP recap and description validation

Разобрали различие класса, объекта и конструктора, независимость полей объектов, методы объекта, private и геттер как написанный нами обычный метод чтения. / Reviewed classes, objects, constructors, instance data, private fields and getters.

В конструкторе Expense проверены null и isBlank до присваивания полей. Порядок с || не вызывает метод у null. / Constructor checks null before isBlank, using short-circuit OR.

Прямыми вызовами проверены три отказа: пустая строка, пробелы, null. Положительный случай и учебный MainSecond также прошли проверку. Временный проверочный код не добавлялся в учебные файлы. / Three rejection cases, a valid object and MainSecond passed isolated checks.

Дальше: закрепить работу с объектами, затем массив Expense. Для самостоятельных задач давать условие без подсказок в примере ввода; код только по просьбе. / Next: objects and an Expense array; keep solutions learner-led.

## Повторный ввод объектов / Retrying object input

Повторили конструктор, поля объекта, this, private, геттеры и переход в catch после throw. Эти темы ещё закрепляем на коде. / Reviewed constructors, instance fields, this, private, getters and exception flow; continued practice is needed.

В MainSecond оба расхода вводятся в отдельных циклах с try/catch. При неположительной сумме конструктор отклоняет объект, ввод повторяется. После успешного создания break завершает цикл; сумма и сравнение идут после обоих циклов. / Both objects use retry loops; comparison runs only after successful creation.

Проверены корректный ввод, ошибки в первом и втором расходе, несколько отказов подряд и равные суммы. Проверка касается целочисленного ввода: текст вместо суммы и переполнение int в учебной сумме пока не обработаны. / Verified valid input, retries for each expense, repeated failures and equal amounts. Non-integer input and int sum overflow remain limitations of this exercise.

Следующее задание — readExpense(Scanner sc), возвращающий Expense; пока не реализовано. / Next: extract readExpense; not implemented yet.

## Метод возвращает объект / Returning an object

Ввод одного расхода вынесен в readExpense(Scanner sc). Внутри while и try/catch, успешный return expense завершает метод вместе с циклом. В main результаты двух вызовов сохраняются в отдельные переменные. / Extracted input and validation retries into an Expense-returning method, called twice from main.

Проверены обычный ввод, ошибки первого и второго расходов, повторные отказы и равные суммы. Следующий шаг — массив Expense; пока не реализован. Ограничения на текстовый ввод и переполнение учебной int-суммы остаются. / Verified normal input, retries and equal amounts. Next: Expense arrays; existing non-integer input and int overflow limitations remain.

## Месячный отчёт и формат занятий / Monthly report and learning format

Ученик заполнил массив Expense через readExpense и вывел объекты отдельным циклом. По просьбе завершить проект ИИ убрал старое сравнение двух объектов и добавил отчёт, long-сумму, остаток, максимум, проверку ввода и описания с пробелами. Это готовая реализация, а не подтверждение самостоятельного освоения. / Learner implemented object-array input/output; AI completed reporting and validation at the learner's request.

Следующий шаг — объяснить путь одного расхода от ввода до отчёта, затем самостоятельно добавить одну функцию. Новый формат: короткие занятия с полезным результатом и еженедельной самостоятельной проверкой. / Next: trace one expense and implement an independent change; use shorter outcome-focused sessions.

## 2026-12-23 — Отчёт завершён / Report scope complete

По просьбе ученика добавлен фильтр расходов строго выше лимита через isAboveLimit, количество и long-сумма выборки. Проверены 7 сценариев: совпадения, пустой массив, равенство лимиту, нулевой лимит, большие суммы, неверный ввод и EOF. Реализацию завершил ИИ; самостоятельное понимание не считаем подтверждённым. / AI completed filtering; seven scenarios passed, learner mastery still requires independent work.

Обновлён календарный план до экзамена. Ближайшая тема — интерфейсы, затем коллекции, параллельно алгоритмы и SQL. / Updated preparation schedule; next: interfaces and collections alongside algorithms and SQL.

## Первый интерфейс / First interface

Разобрали объявление метода без тела, отличие интерфейса от хранения и вывода данных, implements и public-реализацию. Созданы HasAmount и Expense implements HasAmount. Проверено обращение к Expense через тип HasAmount и сборка отчёта. / Introduced interface declarations, implements and public implementations; verified the interface contract and report compilation.

Дальше — общий метод с параметром HasAmount; требуется самостоятельное закрепление полиморфизма. / Next: a common method accepting HasAmount, followed by independent practice.

## Два класса с общим интерфейсом / Two implementations

Добавлен Income с private amount, конструктором и public getAmount. Ввод перенесён из полей Income в main: рекурсивное создание объектов убрано, используется существующий readInt. Метод printAmount(HasAmount item) готов; вызовы из main остаются самостоятельным заданием. / Added Income and moved input into main; common-method calls remain learner practice.

Проверены сборка, доступ к суммам обоих классов через HasAmount и запуск отчёта с вводом дохода. Сумма дохода пока не используется в расчёте бюджета. / Verified compilation, both interface implementations and report execution; income is not integrated into budget calculations.
