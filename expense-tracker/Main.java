import  java.util.Scanner;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

// трекер расходов
void main() {
    Scanner sc = new Scanner(System.in);
    try {
        long sum = 0;
        long ostMoney = 0;
        int[] expenses = new int[100];
        int expenseCount = 0;
        int money = readBudget(sc); // бюджет
        while (true) {
            printMenu();
            int choice = readInt(sc);
            if (choice == 1) {
                System.out.println("Добавление расхода");
                System.out.println("Введите сумму расходов");
                int sumrash = readInt(sc);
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
                printExpenses(expenses, expenseCount);
            } else if (choice == 5) {
                if (expenseCount == 0) {
                    System.out.println("Расходов пока нет");
                } else {
                    printExpenses(expenses, expenseCount);
                    System.out.println("Введите номер расхода");
                    int expense = readInt(sc);
                    if (expense >= 1 && expense <= expenseCount) {
                        int indexExpense = expense - 1;
                        sum = sum - expenses[indexExpense];
                        expenseCount = removeExpense(expenses, expenseCount, indexExpense);
                    } else {
                        System.out.println("Неверный номер расхода");
                    }
                }
            } else if (choice == 6) {
                saveExpenses(money, expenses, expenseCount);
            } else if (choice == 7) {
                BudgetData data = loadExpenses();
                if (data != null) {
                    money = data.budget;
                    expenses = data.expenses;
                    expenseCount = data.count;
                    sum = data.sum;
                }
            } else {
                System.out.println("Неизвестная команда");
                System.out.println("Возможные команды");
                System.out.println();
            }
        }
    }
    catch (java.util.NoSuchElementException e) {
        System.out.println("Ввод завершён. Несохранённые изменения не записаны.");
    }
}

// меню команд
void printMenu(){
    System.out.println("0) Выход / 1) Добавление расхода" +
            " / 2) Сумма расходов / 3) Остаток бюджета / 4) Показать все расходы" +
            " / 5) Удаление расхода / 6) Сохранить расходы" +
            " / 7) Загрузить расходы");
}

// остаток бюджета
long remainingBudget(int budget, long totalExpenses){
    long difference = budget - totalExpenses;
    return difference;
}

// ввод положительного бюджета
int readBudget(Scanner sc){
    System.out.println("Введите Ваш бюджет");
    int money = readInt(sc);
    while (money < 0 || money == 0) {
        System.out.println("Бюджет должен быть больше нуля");
        System.out.println("Введите Ваш бюджет");
        money = readInt(sc);
    }
    return money;
}
// Для текста используется %s, для целого числа - %d.
void printExpenses(int[] expenses, int countExpenses){
    if (countExpenses == 0) {
        System.out.println("Расходов пока нет");
    } else {
        for (int i = 0; i < countExpenses; i++) {
            int numberList = i+1;
            System.out.printf("%d) %d руб.%n", numberList, expenses[i]);
        }
    }
}

// удаление расхода со сдвигом
int removeExpense(int[] expenses, int expenseCount, int index){
        for (int i = index; i < expenseCount - 1; i++){
            expenses[i] = expenses[i + 1];
        }
        expenseCount--;
        expenses[expenseCount] = 0;
        return expenseCount;
}

// ввод целого числа с проверкой
int readInt(Scanner sc){
        while (!sc.hasNextInt()) {
            if(!sc.hasNext()){
                throw new java.util.NoSuchElementException("Ввод завершён");
            }
            System.out.println("Это не целое число. Попробуйте ещё раз:");
            sc.next();
        }
        int number = sc.nextInt();
    return number;
}

// сохранение бюджета и расходов
void saveExpenses(int budget, int[] expenses, int expensesCount){
    String text = budget + "\n";
    for(int i = 0; i < expensesCount; i++){
        text += expenses[i] + "\n";
    }
//    System.out.println(text);
    try{
        Files.writeString(Path.of("expenses.txt"), text);
        System.out.println("Файл сохранен");
    }
    catch (IOException e){
        System.out.println("Не удалось сохранить файл");
    }
}

// чтение бюджета из файла, восстановление уже работает
BudgetData loadExpenses(){
    try{
        String text = Files.readString(Path.of("expenses.txt"));
        Scanner fileScanner = new Scanner(text);
        if (!fileScanner.hasNextInt()){
            System.out.println("В файле отстутствует корректный бюджет");
            return null;
        }
        int loadBudget = fileScanner.nextInt();
        if (loadBudget <= 0 ){
            System.out.println("Бюджет в файле должен быть больше нуля");
            return null;
        }
        int[] loadedEpenses = new int[100];
        int loadedCount = 0;
        long loadedSum = 0;
        while (fileScanner.hasNext()){
            if (!fileScanner.hasNextInt()){
                System.out.println("Некорректный расход в файле");
                return null;
            }
            int exponse = fileScanner.nextInt();
            if (exponse <= 0){
                System.out.println("Расход должен быть больше нуля");
                return null;
            }
            if ( loadedCount < loadedEpenses.length){
                loadedEpenses[loadedCount] = exponse;
                loadedCount++;
                loadedSum += exponse;
            }else {
                System.out.println("В файле больше расходов, чем помещается в массив");
                return null;
            }
        }
        BudgetData data = new BudgetData();
        data.budget = loadBudget;
        data.expenses = loadedEpenses;
        data.count = loadedCount;
        data.sum = loadedSum;
        return data;
    }
    catch (IOException e){
        System.out.println("Не удалось прочитать файл");
        return null;
    }
}

