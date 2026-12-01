import java.util.Scanner;
class forwhilebreakcont {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    // арифметика, четность и максимум из трех
//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int c = sc.nextInt();
//        System.out.println(a + b);
//        System.out.println(a - b);
//        System.out.println(a * b);
//        System.out.println(a / b);
//        System.out.println(a % b);
//        if (a % 2 == 0 ) {
//            System.out.println("even");
//        }
//        else {
//            System.out.println("odd");
//        }
//
//        if (a >= b && a >= c){
//            System.out.println(a);
//        } else if (b >= a && b >= c) {
//            System.out.println(b);
//        }else {
//            System.out.println(c);
//        }

    // високосный год
//        int d = sc.nextInt();
//
//        if (d % 4 == 0 && d % 100 != 0 || d % 400 == 0){
//            System.out.println("YES");
//        }else {
//            System.out.println("NO");
//        }

//        if (a > 0  && a % 2 == 0 ) {
    // знак числа и четность
//            System.out.println("Положительное и четное");
//        }
//        else if (a < 0 && a % 2 != 0 ){
//            System.out.println("Отрицательное и нечетное");
//        }else if ( a > 0 ){
//            System.out.println("Положительное");
//        }
//        else if ( a < 0 ){
//            System.out.println("Отрицательное");
//        }
//        System.out.println("Я начинаю изучать Java!");
//        int a = 5;
//        int b = a;
//        b += 3;
//
    // переменные и деление
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(7 / 2);
//        System.out.println(7 / 2.0);

    // числа по порядку
//        for (int i = 1; i <= 5; i++) {
//            System.out.println(i);
//        }
    // сумма n чисел
//        int n = sc.nextInt();
//        long sum = 0;
//        for (int i = 0; i < n; i++) {
//            int x = sc.nextInt();
//            sum += x;
//        }
//        System.out.println(sum);
    // количество цифр, старая попытка
//        int x = sc.nextInt();
//        int count = 0;
//        while (x > 1) {
//            x = x / 10;
//            count++;
//        }
//        System.out.println(count);
    // числа кратные 3, старая попытка
//        int x = sc.nextInt();
//        for (int i = 1; i < x; i++) {
//            if (i % 3 == 0) {
//                System.out.println(i);
//            }
//        }
    // положительные числа, старая попытка
//        int n = sc.nextInt();
//        for (double i = 1; i <= n; i++){
//            if (i > 0){
//                System.out.println(i);
//            }
//        }
    // максимум, не доделано
//        int n = sc.nextInt();
//        for (int max = 1; max < n; max++){
////            max += 1;
//            System.out.println(max);
//            }
    // подсчет чисел, старая попытка
//        int number = sc.nextInt();
//        int count = 0;
//        for (int i = 0; i < number; i++) {
//            int x = sc.nextInt();
//            if (1 <= i && i <= 1000) {
//                if (i == 0) {
//                    count += 0;
//                } else if (-1 >= i && i >= -1000) {
//                    count += 1;
//                }
//                else {
//                    System.out.println("Takix net");

//                }
//                System.out.println(i);
//                System.out.println(count);
    // количество отрицательных
//        int a = sc.nextInt();
//        int count = 0;
//        for (int i = 0; i < a; i++){
//            int x = sc.nextInt();
//        if (x < 0){
//            count += 1;
//        }
//        }
//        System.out.println(count);
    // максимум из n чисел
//        int n = sc.nextInt();
//        int max = sc.nextInt();
//        for (int i = 1; i < n; i++){
//            int x = sc.nextInt();
//            if (x >= max){
//                max = x;
//            }
//        }
//        System.out.println(max);

    // минимум из n чисел
//        int n = sc.nextInt();
//        int min = sc.nextInt();
//        for (int i = 1; i < n; i++){
//            int x = sc.nextInt();
//            if (x <= min){
//                min = x;
//            }
//        }
//        System.out.println(min);

    // сумма чисел
//        int number = sc.nextInt();
//        int sum = 0;
//        for (int i = 0; i < number; i++) {
//            int x = sc.nextInt();
//            if (1 <= x && x <= 1000) {
//                sum = sum + x;
//            } else if (-1 >= x && x >= -1000) {
//                sum = sum + x;
//            }
//        }
//        System.out.println(sum);
    // сумма цифр
//        int x = sc.nextInt();
//        int sum = 0;
//
//        while (x > 0) {
//            int lastDigit = x % 10;
//            sum += lastDigit;
//            x = x / 10;
//        }
//
//        System.out.println(sum);
    // количество и сумма цифр
//        int x = sc.nextInt();
//        int count = 0;
//        int sum = 0;
//        if (x == 0) {
//            count = 1;
//        }
//        while (x > 0) {
//                int lastDigit = x % 10;
//                sum += lastDigit;
//                x = x / 10;
//                count++;
//        }
//        System.out.println(count);
//        System.out.println(sum);
//

    // количество четных цифр
//        int x = sc.nextInt();
//        int count = 0;
//        if (x == 0) {
//            count = 1;
//        }
//        while (x > 0) {
//            int lastDigit = x % 10;
//            if ( lastDigit % 2 == 0){
//                count++;
//                System.out.print(lastDigit);
//            }
//            x = x / 10;
////            count++;
//        }
//
//       System.out.println(count);

    // перевернуть число
//        int x = sc.nextInt();
//        int result = 0;
//        while (x > 0) {
//            int lastDigit = x % 10;
//            x = x / 10;
//            result = result * 10 + lastDigit;
//
//        }
//        System.out.print(result);
    // максимальная цифра
//    int x = sc.nextInt();
//    int max = 0;
//    while (x > 0){
//        int lastDigit = x % 10;
//        if ( lastDigit > max){
//            max = lastDigit;
//        }
//        x = x / 10;
//
//
//    }
//        System.out.print(max);
    // минимальная цифра
//    int x = sc.nextInt();
//    int min = 9;
//    while (x > 0){
//        int lastDigit = x % 10;
//        if ( lastDigit < min){
//            min = lastDigit;
//        }
//        x = x / 10;
//    }
//        System.out.print(min);

//    System.out.println(max);
    // разница максимальной и минимальной цифры
//        int x = sc.nextInt();
//        int max = 0;
//        int min = 9;
//        if (x == 0) {
//            min = 0;
//        }
//            while (x > 0){
//                int lastDigit = x % 10;
//                if ( lastDigit < min){
//                    min = lastDigit;
//                }
//                    if (lastDigit > max) {
//                    max = lastDigit;
//                }
//                x = x / 10;
//            }
//        System.out.println(max);
//        System.out.println(min);
//        System.out.println(max - min);

    // сколько раз встречается цифра
//        int x = sc.nextInt();
//        int digit = sc.nextInt(); //число ( искомое )
//        int count = 0;
//        if (x == 0 && digit == 0) {
//            count = 1;
//        }
//        while (x > 0){
//            int new_digit = x % 10;
//            if (new_digit == digit){
//                count++;
//            }
//            x = x / 10;
//        }
//        System.out.println(count);
    // сумма четных цифр
//        int x = sc.nextInt();
//        int sum = 0;
//        if (x == 0 ){
//            sum = 0;
//        }
//        while (x > 0){
//            int a = x % 10;
//            if (a % 2 == 0){
//                sum = sum + a;
//            }
//            x = x / 10;
//        }
//        System.out.println(sum);
    // делители числа
//        int n = sc.nextInt();
//        int count = 0;
//        for (int i = 1; i <= n; i++){
//            count++;
////            System.out.println(count);
//            if (n % i == 0){
//                System.out.println(i);
//            }
//        }
    // количество делителей
//        int n = sc.nextInt();
//        int count = 0;
//        for (int i = 1; i <= n; i++){
//            if (n % i == 0){
//                count++;
//            }
//        }
//        System.out.println(count);
    // проверка на простое число
//        int n = sc.nextInt();
//        int count = 0;
//        for (int i = 1; i <= n; i++) {
//            if (n % i == 0) {
//                count++;
//            }
//        }
//                if (count == 2) {
//                    System.out.println("YES");
//                } else {
//                    System.out.println("NO");
//                }
    // простые числа до n
//        int n = sc.nextInt();
//        for (int b = 2; b <= n; b++) {
//            int count = 0;
//            for (int i = 1; i <= b; i++) {
//                if (b % i == 0) {
//                    count++;
//                }
//            }
//                if (count == 2) {
//                    System.out.println(b);
//                    }
//                    }
//                    }

    // прямоугольник из звезд
//        int rows = sc.nextInt();
//        int columns = sc.nextInt();
//        for (int i = 0; i < rows; i++) {
//            for (int d = 0; d < columns; d++) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }

    // треугольник из звезд
//        int rows = sc.nextInt();
//        for (int i = 1; i <= rows; i++){
//            for (int d = 0; d < i; d++){
//                System.out.print("*");
//            }
//            System.out.println();
//
//        }
    // обратный треугольник
//        int rows = sc.nextInt();
//        for (int i = rows; i >= 1; i--){
//            for ( int d = 0; d < i; d++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

    // сумма до отрицательного, break
//        int sum = 0;
//        while (true) {
//            int x = sc.nextInt();
//            if (x < 0){
//                break;
//            }
//            else {
//                sum = x + sum;
//            }
//        }
//System.out.println(sum);
    // первое кратное 7, break
//        int n = sc.nextInt();
//        for (int i = 0; i < n; i++)
//        {
//            int x = sc.nextInt();
//            if (x % 7 == 0){
//                System.out.println(x);
//                break;
//            }

//        }
    // сумма неотрицательных, continue
//        int n = sc.nextInt();
//        int sum = 0;
//        for (int i = 0; i < n; i++){
//            int x = sc.nextInt();
//            if (x < 0){
//                continue;
//            }
//            sum = x + sum;
//        }
//        System.out.println(sum);
    // количество и сумма положительных
//        int n = sc.nextInt(); //кол-во положительный
//        int sum = 0; // сумма положительных
//        int count = 0;
//        for (int i = 0; i < n; i++){
//            int x = sc.nextInt();
//            if (x < 0){
//                continue;
//            }
//            if (x > 0){
//                count++;
//                sum = x + sum;
//            }
//        }
//        System.out.println(count);
//        System.out.println(sum);

    // максимальное четное
//        int n = sc.nextInt(); //кол-во положительный
//        int max = 0;
//        boolean found = false;
//        for (int i = 0; i < n; i++){
//            int x = sc.nextInt();
//            if (x % 2 !=0 ){
//                continue;
//            }
//            if (found == false){
//                max = x;
//                found = true;
//            } else if (x > max) {
//                max = x;
//            }
//        }
//        if (found == true){
//            System.out.println(max);
//        }else {
//            System.out.println("NO");
//        }

    // минимальное положительное
//        int n = sc.nextInt(); //кол-во положительный
//        int min = 0;
//        boolean found = false;
//        for (int i = 0; i < n; i++){
//            int x = sc.nextInt();
//            if (x <= 0 ){
//                continue;
//            }
//            if (found == false){
//                min = x;
//                found = true;
//            } else if (x < min) {
//                min = x;
//            }
//        }
//        if (found == true){
//            System.out.println(min);
//        }else {
//            System.out.println("NO");
//        }
    // самая длинная серия положительных
//        int n = sc.nextInt();
//        int current = 0; //текущ
//        int best = 0; // лучшая/
//        for ( int i = 0; i < n; i++){
//            int x = sc.nextInt();
//            if (x > 0 && x != 0){
//                current++;
//            }else {
//                current = 0;
//            } if (current > best){
//                best = current;
//            }
//        }
//        System.out.println(best);
    // таблица умножения
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++){
            for (int d = 1; d <= n; d++){
                System.out.print((i * d) + " ");
            }
            System.out.println();
        }
    }

            }
















