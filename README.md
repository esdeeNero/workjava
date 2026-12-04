# Java: путь к стажировке / Internship preparation

Учебный репозиторий подготовки к Java-отбору Т‑Банка. Здесь сохраняются собственные решения, промежуточные попытки и план занятий. / A learning repository with exercises, intermediate attempts and a study roadmap.

## Сейчас / Current status

**4 декабря 2026: базовые методы завершены. Дальше — консольный трекер расходов.**

**December 4, 2026: basic methods completed. Next: console expense tracker.**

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

Следующий этап — консольный трекер расходов, который ученик пишет по шагам. Проект ещё не начат. / Next: a learner-written console expense tracker. Not started yet.
