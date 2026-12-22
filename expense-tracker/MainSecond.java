import java.util.Scanner;

// два расхода: сумма и сравнение
void main() {
    Scanner sc = new Scanner(System.in);
    Expense expense;

    // повторяем ввод первого расхода до успешного создания
    while (true) {
        try {
            System.out.println("Введите сумму и описание первого расхода:");
            int amount = sc.nextInt();
            String description = sc.next();
            expense = new Expense(amount, description);
            break;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    // повторяем ввод второго расхода до успешного создания
    Expense secExpense;
    while (true) {
        try {
            System.out.println("Введите сумму и описание второго расхода:");
            int secAmount = sc.nextInt();
            String secDescription = sc.next();
            secExpense = new Expense(secAmount, secDescription);
            break;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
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
