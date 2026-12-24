import java.util.NoSuchElementException;
import java.util.Scanner;

// отчет по расходам за месяц
void main() {
    Scanner sc = new Scanner(System.in);
    try {
        System.out.println("Введите сумму дохода:");
        int incomeAmount = readInt(sc, 1, Integer.MAX_VALUE);
        Income income = new Income(incomeAmount);

        System.out.println("Бюджет на месяц в рублях:");
        int budget = readInt(sc, 1, Integer.MAX_VALUE);
        System.out.println("Количество расходов (от 0 до 1000):");
        int count = readInt(sc, 0, 1000);
        Expense[] expenses = new Expense[count];
        for (int i = 0; i < expenses.length; i++) {
            System.out.println("Расход " + (i + 1) + ":");
            expenses[i] = readExpense(sc);
        }
        System.out.println("Показать расходы строго выше суммы (0 — все расходы):");
        int limit = readInt(sc, 0, Integer.MAX_VALUE);
        printReport(budget, expenses);
        printAboveLimit(expenses, limit);
    } catch (NoSuchElementException e) {
        System.out.println("Ввод завершён. Отчёт не сформирован.");
    }
}

// ввод одного расхода с проверкой конструктора
Expense readExpense(Scanner sc) {
    while (true) {
        System.out.println("Сумма в рублях:");
        int amount = readInt(sc, 1, Integer.MAX_VALUE);
        System.out.println("Описание:");
        String description = sc.nextLine().strip();
        try {
            return new Expense(amount, description);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            System.out.println("Введите расход заново.");
        }
    }
}

// число читаем отдельной строкой
int readInt(Scanner sc, int min, int max) {
    while (true) {
        String text = sc.nextLine().strip();
        try {
            int number = Integer.parseInt(text);
            if (number >= min && number <= max) {
                return number;
            }
            System.out.printf("Введите число от %d до %d:%n", min, max);
        } catch (NumberFormatException e) {
            System.out.println("Введите целое число:");
        }
    }
}

// итог месяца по всем объектам массива
void printReport(int budget, Expense[] expenses) {
    System.out.println();
    System.out.println("Отчёт за месяц");
    long total = 0;
    Expense largest = null;
    for (int i = 0; i < expenses.length; i++) {
        System.out.print((i + 1) + ") ");
        expenses[i].printInfo();
        total += expenses[i].getAmount();
        if (largest == null || expenses[i].getAmount() > largest.getAmount()) {
            largest = expenses[i];
        }
    }
    if (expenses.length == 0) {
        System.out.println("Расходов пока нет");
    }
    System.out.println("Бюджет: " + budget + " руб.");
    System.out.println("Общая сумма: " + total + " руб.");
    long remaining = budget - total;
    System.out.println("Остаток бюджета: " + remaining + " руб.");
    if (remaining < 0) {
        System.out.println("Бюджет превышен на " + (-remaining) + " руб.");
    }
    if (largest != null) {
        System.out.println("Самый дорогой расход: " + largest.getDescription()
                + " — " + largest.getAmount() + " руб.");
    }
}

// крупные расходы по выбранному лимиту
void printAboveLimit(Expense[] expenses, int limit) {
    System.out.println("Расходы выше " + limit + " руб.:");
    int count = 0;
    long total = 0;
    for (int i = 0; i < expenses.length; i++) {
        if (expenses[i].isAboveLimit(limit)) {
            expenses[i].printInfo();
            count++;
            total += expenses[i].getAmount();
        }
    }
    if (count == 0) {
        System.out.println("Таких расходов нет");
    } else {
        System.out.println("Найдено: " + count + ", сумма: " + total + " руб.");
    }
}

// сумма любого объекта с договором HasAmount
void printAmount(HasAmount item) {
    System.out.println("Сумма: " + item.getAmount());
}
