import java.util.Scanner;

// консольный сокращатель ссылок
void main() {
    Scanner sc = new Scanner(System.in);
    int linkCount = 0;
    String[] urls = new String[100];
    String[] codes = new String[100];
    int[] clicks = new int[100];

    while (true) {
        printMenu();
        int choice = readInt(sc);
        if (choice == 1) {
            if (linkCount < urls.length) {
                System.out.println("Введите ссылку:");
                urls[linkCount] = sc.next();
                String code = "a" + (linkCount + 1);
                codes[linkCount] = code;
                linkCount++;
                System.out.println("Код: " + code);
            } else {
                System.out.println("Места больше нет");
            }
        } else if (choice == 2) {
            System.out.println("Пока не реализовано");
        } else if (choice == 3) {
            if (linkCount == 0) {
                System.out.println("Ссылок пока нет");
            } else {
                for (int i = 0; i < linkCount; i++) {
                    System.out.println((i + 1) + ") " + codes[i] + " -> "
                            + urls[i] + " (переходов: " + clicks[i] + ")");
                }
            }
        } else if (choice == 0) {
            break;
        } else {
            System.out.println("Неизвестная команда");
        }
    }
}
// меню
void printMenu(){
    System.out.println("0) Выход / 1) Сократить" +
            " / 2) Открыть по коду / 3) Статистика");
}

// чтение целого числа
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