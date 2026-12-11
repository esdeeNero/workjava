
public class Expense {
    private int amount;
    private String description;


    // создание расхода
    Expense(int amount, String description) {
        this.amount = amount;
        this.description = description;
    }

    // вывод расхода
    void printInfo() {
        System.out.println(description + ": " + amount + " руб.");
    }

    // проверка лимита
    boolean isAboveLimit(int limit) {
        if (amount > limit) {
            return true;
        } else {
            return false;
        }
    }
    // получить сумму
    int getAmount() {
        return amount;
    }
    // получить описание
    String getDescription() {
        return description;
    }
}
