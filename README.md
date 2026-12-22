# Java: учебная практика / Java learning

Здесь мои задачи, первый проект и план подготовки. Учусь с ИИ-наставником: пишу попытки, разбираю ошибки и проверяю результат. / Exercises, a first project and a study roadmap; learner-written practice with AI guidance.

## Сейчас / Current status

Закрепляем ООП: конструкторы, закрытые поля и повторный ввод после ошибки. Следующий шаг — метод readExpense, возвращающий объект. / Practicing OOP and retrying invalid expenses; next: an object-returning readExpense method.

| Папка или файл | Что внутри / Contents |
| --- | --- |
| [url_shortener](url_shortener/) | Консольный сокращатель: добавление и статистика; поиск кода ещё впереди / URL shortener, lookup not implemented |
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

Expense.java и MainSecond.java в expense-tracker — отдельное упражнение, не замена рабочего трекера. Два расхода читаются с клавиатуры, выводятся, складываются и сравниваются через геттеры. / Separate exercise with two Expense objects, constructors, private fields and getters.

Конструктор Expense отклоняет неположительную сумму через IllegalArgumentException; MainSecond обрабатывает исключение. Описание защищено от null, пустой строки и пробелов. Для каждого расхода сделан отдельный цикл повторного ввода с try/catch: после ошибки конструктора можно попробовать снова. Следующий шаг — вынести повторяющийся код в readExpense(Scanner sc). / Constructor validates amounts and descriptions; both inputs retry validation failures. Next: extract readExpense(Scanner sc).
