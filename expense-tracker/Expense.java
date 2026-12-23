
public class Expense implements HasAmount {
    private int amount;
    private String description;



    // создание расхода
    Expense(int amount, String description) {
        if (amount <= 0){
            throw new IllegalArgumentException("Сумма расхода должна быть больше нуля");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Описание расхода не должно быть пустым");
        }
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
    public int getAmount() {
        return amount;
    }
    // получить описание
    String getDescription() {
        return description;
    }
}
