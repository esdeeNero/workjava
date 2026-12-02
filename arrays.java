import java.util.Scanner;
import java.util.Arrays;
void main() {
    Scanner sc = new Scanner(System.in);
    // индексы массива
//    int[] numbers = {8, 3, 12, 5};
//    System.out.println(numbers[1]);
//    System.out.println(numbers[2]);

    // ввод и вывод массива
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//
//    for (int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//     System.out.println(Arrays.toString(numbers));

// Вывод через пробел. Это отдельный пример печати уже заполненного массива.
//    for (int i = 0; i < numbers.length; i++) {
//        System.out.print(numbers[i] + " ");
//    }
//    System.out.println();

    // каждый элемент +1
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    for (int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//
//    for (int d = 0; d < n; d++) {
//        numbers[d] = numbers[d] + 1;
//    }
//    System.out.println(Arrays.toString(numbers));

    // вывод массива с конца
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    for(int i = 0; i < n; i++){
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = n - 1; d >= 0; d--) {
//        System.out.print(numbers[d] + " ");
//    }
//    System.out.println();
//    System.out.println(Arrays.toString(numbers));
//

    // замена отрицательных на 0
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//        for (int d = 0; d < n; d++) {
//            if (numbers[d] < 0){
//                numbers[d] = 0;
//
//            }
//        }
//    System.out.println(Arrays.toString(numbers));


    // индекс первого отрицательного
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    int index = -1;
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = 0; d < n; d++) {
//        if (numbers[d] < 0){
//            index = d;
//            break;
//        }
//    }
////    System.out.println(Arrays.toString(numbers));
//    System.out.println(index);

    // индекс последнего отрицательного
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    int index = -1;
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = 0; d < n; d++) {
//        if (numbers[d] < 0){
//            index = d;
//        }
//    }
//    System.out.println(index);

    // индекс максимального элемента
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    int max_index = 0;
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = 0; d < n; d++) {
//        if (numbers[d] > numbers[max_index]){
//            max_index = d;
//        }
//    }
//    System.out.println(max_index);

    // обмен первого и последнего
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//        int temp = numbers[0];
//            numbers[0] = numbers[n - 1];
//            numbers[n - 1] = temp;
//
//    System.out.println(Arrays.toString(numbers));

    // обмен минимума и максимума
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    int max_index = 0;
//    int min_index = 0;
//    for(int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = 1; d < n; d++){
//        if (numbers[d] < numbers[min_index]) {
//            min_index = d;
//        }
//        if (numbers[d] > numbers[max_index]) {
//            max_index = d;
//        }
//    }
//    int temp = numbers[min_index];
//    numbers[min_index] = numbers[max_index];
//    numbers[max_index] = temp;
//
////    System.out.println(min_index);
////    System.out.println(numbers[min_index]);
//    System.out.println(Arrays.toString(numbers));
//
    // разворот массива
//    int n = sc.nextInt();
//    int[] numbers = new int [n];
//    for (int i = 0; i < n; i++) {
//        numbers[i] = sc.nextInt();
//    }
//    for (int d = 0; d < n / 2; d++) {
//       int new_i =  numbers[d];
//       numbers[d] = numbers[n - 1 - d];
//       numbers[n-1-d] = new_i;
//    }
////    int start = numbers[0];
////    numbers[0] = numbers[n - 1];
////    numbers[n - 1] = start;
//
//    System.out.println(Arrays.toString(numbers));

    // количество равных соседних пар
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    for (int i = 0; i < n; i++){
//        numbers[i] = sc.nextInt();
//    }
//    int count = 0;
//    for (int d = 0; d < n - 1; d++) {
//        if (numbers[d] == numbers[d + 1]) {
//            count++;
//        }
//    }
//    System.out.println(Arrays.toString(numbers));
//    System.out.println(count);

    // проверка порядка по неубыванию
//    int n = sc.nextInt();
//    int[] numbers = new int[n];
//    boolean sorted = true;
//    for (int i = 0; i < n; i++){
//        numbers[i] = sc.nextInt();
//    }
//    for(int b = 0; b < n - 1; b++) {
//        if (numbers[b] > numbers[b + 1]) {
//            sorted = false;
//            break;
//        }
//    }
//        if (sorted == false){
//            System.out.println("NO");
//        }else {
//            System.out.println("YES");
//        }

    // расходы выше лимита: количество дней и сумма
    int n = sc.nextInt();
    int[] numbers = new int[n];
//    boolean sorted = true;
    int count = 0;
    int sum = 0;
    for (int i = 0; i < n; i++){
        numbers[i] = sc.nextInt();
    }
    int limit = sc.nextInt();
    for(int b = 0; b < n; b++) {
        if (numbers[b] > limit) {
            count++;
            sum = numbers[b] + sum;
//            sorted = false;
        }
    }
    System.out.print(count);
    System.out.println();
    System.out.print(sum);
//    if (sorted == false){
//        System.out.println(count);
//        System.out.println(sum);
//    }else {
//        System.out.println(0);
//        System.out.println(0);

}
