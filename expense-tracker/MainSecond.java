import java.util.Scanner;

// два расхода: сумма и сравнение
void main() {
    Scanner sc = new Scanner(System.in);
    Expense expense;

    // повторяем ввод первого расхода до успешного создания
    System.out.println("Введите сумму и описание первого расхода:");
    expense = readExpense(sc);

    // повторяем ввод второго расхода до успешного создания
    Expense secExpense;
    System.out.println("Введите сумму и описание второго расхода:");
    secExpense = readExpense(sc);

    expense.printInfo();
    secExpense.printInfo();
    int sum = expense.getAmount() + secExpense.getAmount();
    System.out.println("Общая сумма: " + sum);
    if (expense.getAmount() < secExpense.getAmount()) {
        System.out.println("Дороже: " + secExpense.getDescription());
    } else if (expense.getAmount() == secExpense.getAmount()) {
        System.out.println("Суммы равны");
    } else {
        System.out.println("Дороже: " + expense.getDescription());
    }
}

// ввод расхода с повторной попыткой
Expense readExpense(Scanner sc) {
    while (true) {
        try {
            int amount = sc.nextInt();
            String description = sc.next();
            Expense expense = new Expense(amount, description);
            return expense;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
