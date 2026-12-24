# План обучения / Learning roadmap

Обновлено / Updated: 2026-12-23.

Цель: подготовиться к отбору на Java-стажировку Т‑Банка. Выполненный пункт означает, что тема отработана на базовых упражнениях, а не освоена безошибочно. / Goal: prepare for a Java internship selection. Completed items indicate basic practice, not mastery.

## Порядок тем / Topic sequence

- [x] 1. Ввод, переменные, арифметика, условия / Input, variables, arithmetic, conditions.
- [x] 2. for, while, границы и вложенные циклы / Loops, boundaries and nesting.
- [x] 3. Суммы, счётчики, минимум/максимум, цифры и делители / Sums, counters, extrema, digits and divisors.
- [x] 4. break, continue, boolean found, серии чисел / Loop control, found flags and streaks.
- [x] 5. Базовые массивы: ввод, вывод, изменение, поиск индексов, обмен, разворот и соседи / Basic arrays completed: input, output, mutation, index search, swaps, reversal and neighbors.
- [x] 6. Базовые строки и методы: параметры, return, массивы, ранний выход и вызов метода из метода / Basic strings and methods completed.
- [ ] 7. Алгоритмы: сложность, сортировки, бинарный поиск, задачи на массивы и строки / Complexity, sorting, binary search and practice.
- [ ] 8. ООП: классы, объекты, конструкторы, инкапсуляция, интерфейсы / OOP fundamentals.
- [ ] 9. Java Core: исключения, сравнение объектов, equals/hashCode, generics / Exceptions, object equality and generics.
- [ ] 10. Коллекции: ArrayList, HashSet, HashMap / Collections.
- [ ] 11. Stream API: filter, map, сбор результатов / Stream processing.
- [ ] 12. SQL: SELECT, фильтры, агрегаты, GROUP BY, JOIN, подзапросы / SQL fundamentals. Изучаем параллельно после базовых тем / Study alongside later Java topics.
- [ ] 13. Git, HTTP и основы Spring; понимание учебного проекта / Git, HTTP, basic Spring and project understanding.
- [ ] 14. Задачи с таймером, тесты Java, чтение кода и пробные интервью / Timed practice, Java quizzes, code reading and mock interviews.

## Как занимаемся / Learning format

Короткое объяснение → пример и трассировка → самостоятельная попытка → подсказка без готового решения → разбор ошибок → повторение новой задачей. / Short explanation → example and trace → independent attempt → hints → review → transfer to another problem.

Учитываем крайние случаи: ноль, отрицательные, равные значения, один элемент, отсутствие подходящего ответа. Если непонятна конкретная тема, добавляем точечную практику. / Test edge cases and add targeted practice when needed.

## Сроки / Dates

По информации пользователя из личного кабинета, набор 2027 года, московское время. / User-provided selection schedule, 2027, Moscow time.

- Программирование / Programming: 25 января 11:00 — 31 января 23:59.
- Проверка первого этапа / First-stage review: до 1 февраля 19:00.
- Основы языка / Language test: 2 февраля 00:00 — 4 февраля 23:59, только после прохождения первого этапа / only after passing stage one.
- Результаты / Results: до 19 марта 19:00; интервью и обратная связь возможны раньше / interviews and feedback may arrive earlier.

До конца декабря — основа Java и структуры данных; январь — дальнейшее изучение, SQL и рост доли тренировочных испытаний. Это ориентир, корректируем по решениям. / Target: language fundamentals and basic data structures in December; further learning, SQL and more timed practice in January. Adjust based on performance.

Срок доступности экзамена не равен длительности попытки: правила проверяем на карточке экзамена. Анкету готовим заранее. / Check attempt duration on the exam card and prepare the application early.

## Источники / Sources

- [Java-стажировка / Internship](https://education.tbank-online.com/start/java/)
- [Официальные материалы / Official materials](https://education.tbank.ru/study/conspectus/)
- [Java-интервью: ориентир, не точный формат стажировки / General interview guide](https://www.tbank.ru/career/it/interview/java/)
- [Дополнительное видео преимущественно о middle-интервью / Supplementary middle-level interview video](https://www.youtube.com/watch?v=X7Nc1hdcHB8)

Kafka, Kubernetes, глубокая JVM и системный дизайн не являются ближайшим приоритетом. / Advanced infrastructure and system design are deferred.

Предпочтение: на точечный вопрос отвечать прямо, без готового кода. Решение давать только по просьбе. / Preference: answer focused questions directly; provide full solutions only when requested.

## Предыдущие этапы проекта / Previous project checkpoints

Консольный трекер начат в Main.java: меню, добавление расходов, сумма и остаток готовы. remainingBudget и readBudget готовы; массив на 100 расходов добавлен. Команда 4 для списка готова. printExpenses готов; выбор записи для команды 5 работает. Дальше — удаление со сдвигом массива, затем развиваем проект вместе с классами, коллекциями и файлами. Экзаменационные задачи сохраняем параллельно. / Console tracker started: menu, expense input, total and remainder implemented. Budget methods and fixed-capacity expense storage implemented. Expense listing implemented. printExpenses and record selection implemented. Next: deletion with array shifting, then classes, collections and files alongside exam practice.

Текущая точка: удаление, проверка ввода и сохранение в файл готовы. Дальше — чтение и проверка сохранённых данных, затем классы и коллекции. / Current checkpoint: deletion, input validation and file saving completed. Next: load and validate saved data, then classes and collections.

Загрузка начата: команда 7 читает и выводит бюджет. Дальше — чтение остальных расходов, затем валидация и восстановление состояния. / Loading started: command 7 reads and prints the budget. Next: read expenses, then validate and restore state.

## Актуальный следующий шаг / Current next step

2026-12-10: первая версия expense-tracker завершена, итоговая проверка 27 сценариев пройдена. Загрузка, long и EOF реализованы. Следующий блок — классы и ООП: поля, объекты, конструкторы и инкапсуляция. Развивать проект вместе с этими темами, не расширять первую версию бесконечно. / First release completed and verified. Next: OOP, fields, objects, constructors and encapsulation.

Алгоритмические задачи и SQL сохраняются в общей программе. / Algorithm practice and SQL remain in the roadmap.

## Текущая практика / Current practice

ООП: Expense, объекты, конструктор, this, методы объекта, private и геттеры отработаны на упражнениях. Дальше — проверка суммы в конструкторе через IllegalArgumentException и обработка в вызывающем коде. / Next: constructor validation and handling.

Второй проект: [сокращатель ссылок](url_shortener/README.md), начат с Claude. Сейчас массивы, коды a1/a2 и статистика. Следующее проектное задание — команда 2: поиск кода, счётчик и вывод URL. Дальнейшие ступени: генератор, файл, Link, ArrayList/HashMap, затем Spring/HTTP и SQL. Spring-версию планируем после экзамена. / URL shortener stages follow the linked README; web version deferred until after the exam.

Проектам выделяем часть занятий; алгоритмы, Java Core и SQL остаются основной подготовкой. / Projects support, rather than replace, core preparation.

2026-12-14: проверка положительности в Expense и catch в MainSecond готовы. Дальше — проверка описания (null, пустая строка и пробелы) и закрепление инкапсуляции. / Constructor validation completed; next: description validation and encapsulation practice.

2026-12-15: проверка описания в конструкторе выполнена. Повторены класс/объект, конструктор, поля, методы объекта и назначение геттеров. Далее — закрепить работу с объектами и перейти к массиву Expense. / Description validation completed; reviewed core OOP concepts. Next: object practice and Expense arrays.

## Ближайшее упражнение / Next exercise

Массив Expense и месячный отчёт готовы. Сначала разобрать readExpense, readInt и printReport; затем самостоятельно добавить одну небольшую функцию. Реализация с помощью ИИ не означает, что тема освоена. / Report completed with AI assistance; walkthrough and independent change come next.

## Обновлённый формат занятий / Updated learning format

Занятие 25–40 минут: короткое повторение, одна полезная функция, проверка и объяснение своими словами. В день с низкой энергией — 10 минут на одну маленькую задачу. Раз в неделю самостоятельная задача без подсказок и пересмотр нагрузки. Прогресс отмечаем по тому, что могу объяснить и изменить сам. / Short sessions with one useful outcome, a small minimum on low-energy days and weekly independent practice.

На ближайшие три занятия сохраняем Java: разбираем отчёт, меняем его самостоятельно, затем подводим итог. Вопрос о Python и AI-инженерии решаем отдельно после обсуждения интересов и пробной задачи, без обещаний более лёгкого пути. / Three Java sessions before reviewing direction; a Python/AI trial remains optional and unstarted.

## Подготовка до отбора / Selection preparation

На 23 декабря до указанного пользователем старта экзамена 25 января — 33 дня. До начала теста языка 2 февраля — 41 день. Официальная страница подтверждает экзамен 25–31 января, тест 2–4 февраля и старт стажировки весной 2027 года; точная дата интервью неизвестна. Источник: https://education.tbank.ru/start/java/. / 33 days to the user-provided programming date, 41 to the language test; interview/start dates unknown.

Рабочий бюджет времени: 15–18 часов в неделю, около 70–85 часов до 25 января. Это оценка нагрузки, не гарантия прохождения. Часы: примерно 40% алгоритмы, 35% Java Core, 20% SQL и 5% разбор проекта/анкета. / Estimated preparation workload, not an outcome guarantee.

- 23–29 декабря: ООП, интерфейс, ArrayList, самостоятельные задачи на массивы; простые SELECT и WHERE.
- 30 декабря – 5 января: equals/hashCode, generics, HashSet/HashMap; частоты элементов; SQL-агрегаты.
- 6–12 января: сложность, сортировка, бинарный поиск, базовые задачи; JOIN и GROUP BY.
- 13–19 января: смешанные задачи с таймером, исключения, Java Core и базовый Stream API; исправление выявленных пробелов.
- 20–24 января: пробный контест, чтение кода, повторение, анкета и объяснение проекта.
- 25–31 января: экзамен по правилам личного кабинета; подготовка к тесту Java без помощи в решении действующего отбора.
- 1–4 февраля: повторение основ языка; дальнейшие интервью по приглашению.

Месячный отчёт завершён, новые функции откладываем. Первый интерфейс HasAmount подключён к Expense, getAmount сделан public. Следующий шаг — применить тип HasAmount в общем методе, объяснить пользу договора, затем перейти к ArrayList. Полиморфизм ещё не закреплён. / First interface implemented; next: use its type in a common method, then ArrayList.

Текущая практика интерфейсов: Income и Expense реализуют HasAmount. В main добавлены ввод и создание Income; printAmount принимает HasAmount. Следующее действие ученика — вызвать printAmount для income, затем для расхода из массива. Вызовы пока не добавлены. / Next: call the common method for both object types.
