# Java: путь к стажировке / Internship preparation

Учебный репозиторий подготовки к Java-отбору Т‑Банка. Здесь сохраняются собственные решения, промежуточные попытки и план занятий. / A learning repository with exercises, intermediate attempts and a study roadmap.

## Сейчас / Current status

**3 декабря 2026: базовые строки завершены, начали методы. Следующая задача — countEven с вызовом isEven.**

**December 3, 2026: basic strings completed; methods started. Next: countEven calling isEven.**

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

`func.java`: сохранены упражнения на параметры, return, строки и массивы. Все блоки сейчас закомментированы, main пустой. Для запуска включи нужный метод и его вызов. / Method exercises are preserved; all blocks are currently commented out and main is empty. Enable the chosen method and its call to run it.

```sh
java func.java
```

Следующая задача: countEven принимает массив, считает чётные через вызов isEven и возвращает количество. Пока не решена. / Next: countEven counts even array elements by calling isEven; not implemented yet.
