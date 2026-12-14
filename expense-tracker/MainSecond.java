import java.util.Scanner;
// два расхода: сумма и сравнение
void main() {
    //    Expense expense = new Expense(80, "Транспорт");;
    try {


        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();
        String description = sc.next();
        Expense expense = new Expense(amount, description);
        int secAmount = sc.nextInt();
        String secDescription = sc.next();
        Expense secExpense = new Expense(secAmount, secDescription);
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
    }catch (IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
}
