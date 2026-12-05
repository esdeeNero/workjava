import  java.util.Scanner;
// трекер расходов
void main() {
    Scanner sc = new Scanner(System.in);
    int sum = 0;
    int ostMoney = 0;
    int[] expenses = new int[100];
    int expenseCount = 0;
    int money = readBudget(sc);
    while (true) {
        printMenu();
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.println("Добавление расхода");
            System.out.println("Введите сумму расходов");
            int sumrash = sc.nextInt();
            if (sumrash > 0) {
                if (expenseCount < expenses.length) {
                    expenses[expenseCount] = sumrash;
                    expenseCount++;
                    sum += sumrash;
                } else {
                    System.out.println("Достигнут лимит расходов");
                }
            } else {
                System.out.println("Расход должен быть больше нуля");
            }
        } else if (choice == 2) {
            System.out.println("Сумма расходов");
            System.out.println(sum);
        } else if (choice == 0) {
            System.out.println();
            break;
        } else if (choice == 3) {
            System.out.println("Остаток бюджета");
            ostMoney = remainingBudget(money, sum);
            System.out.println(ostMoney);
            if (ostMoney < 0) {
                System.out.println("Бюджет превышен");
            }
        } else if (choice == 4) {
            if (expenseCount == 0) {
                System.out.println("Расходов пока нет");
            } else {
                for (int i = 0; i < expenseCount; i++) {
                    System.out.println(expenses[i]);
                }
            }
        } else {
            System.out.println("Неизвестная команда");
            System.out.println("Возможные команды");
            System.out.println();
        }
    }
}
// меню команд
void printMenu(){
    System.out.println("0) Выход / 1) Добавление расхода" +
            " / 2) Сумма расходов / 3) Остаток бюджета / 4) Показать все расходы");
}

// остаток бюджета
int remainingBudget(int budget, int totalExpenses){
    int difference = budget - totalExpenses;
    return difference;
}

// ввод положительного бюджета
int readBudget(Scanner sc){
    System.out.println("Введите Ваш бюджет");
    int money = sc.nextInt();
    while (money < 0 || money == 0) {
        System.out.println("Бюджет должен быть больше нуля");
        System.out.println("Введите Ваш бюджет");
        money = sc.nextInt();
    }
    return money;
}
