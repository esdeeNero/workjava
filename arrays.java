import java.util.Scanner;
import java.util.Arrays;
void main() {
    Scanner sc = new Scanner(System.in);
    // Разминка. Индекс — номер ячейки, numbers[индекс] — число внутри.
//    int[] numbers = {8, 3, 12, 5};
//    System.out.println(numbers[1]);
//    System.out.println(numbers[2]);

    //числа как строка через запятую
    // ============================================================
    // Массив 1. Ввели числа, вывели красиво через запятую. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 2. Прибавляем единицу к каждой ячейке. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 3. Печатаем с конца. Сам массив не трогаем. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 4. Минусовые числа меняем на нули. Готово.
    // ============================================================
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


    // ============================================================
    // Массив 5. Ищем индекс первого отрицательного. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 6. Теперь индекс последнего отрицательного. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 7. Ищем индекс максимума, а не само число. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 8. Меняем первое и последнее местами через temp. Готово.
    // ============================================================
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

    // ============================================================
    // Массив 9. Меняем минимум и максимум местами. Пока попытка, не доделано.
    // ============================================================
    // Продолжить отсюда: сначала найти оба индекса, потом сделать обмен.
    // В этой попытке ошибки пока сохранены, чтобы разобрать самому.
    int n = sc.nextInt();
    int[] numbers = new int[n];
    int max_index = 0;
    int min_index = 0;
    for(int i = 0; i < n; i++) {
        numbers[i] = sc.nextInt();
    }
    for (int d = 1; d < n; d++){
        if (d < numbers[min_index]){
            min_index = d;
        } if (d > numbers[max_index]){
            max_index = d;
        }
        numbers[min_index] = numbers[max_index];
        numbers[max_index] = min_index;
    }

    System.out.println(Arrays.toString(numbers));
}
