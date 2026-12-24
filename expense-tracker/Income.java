public class Income implements HasAmount {
    private int amount;

    Income(int amount) {
        this.amount = amount;
    }

    // получить сумму дохода
    public int getAmount() {
        return amount;
    }
}
