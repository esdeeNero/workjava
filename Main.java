import  java.util.Scanner;
// трекер расходов
void main() {
    Scanner sc = new Scanner(System.in);
    int sum = 0;
    System.out.println("Введите Ваш бюджет");
    int money = sc.nextInt();
    int ostMoney = 0;
    while (true) {
        printMenu();
        int choice = sc.nextInt();
        if (choice == 1) {
            System.out.println("Добавление расхода");
            System.out.println("Введите сумму расходов");
            int sumrash = sc.nextInt();
            if (sumrash > 0){
                sum += sumrash;
            }else {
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
            ostMoney = money - sum;
            System.out.println(ostMoney);
            if ( ostMoney < 0){
                System.out.println("Бюджет превышен");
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
            " / 2) Сумма расходов / 3) Остаток бюджета");
}
