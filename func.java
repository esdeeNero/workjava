// вызов метода и вывод результата
void main() {
//    int result = multiply(4, 6);
//    System.out.println(result);

//    int result = max(3,8);
//    System.out.println(result);

//        boolean result = isEven(6);
//        System.out.println(result);

//    int result = sumDigit(1234);
//    System.out.println(result);

//    int result = countLetter("banana", 'a');
//    System.out.println(result);

//    int result = sumArray(new int[] {3, -2, 7});
//    System.out.println(result);

//    int result = countPositive(new int[] {3, -2, 7, 0});
//    System.out.println(result);

//    boolean result = containsNumber(new int[] {3, -2, 7}, 7);
//    System.out.println(result);

//    boolean result = isPalindrome("java");
//    System.out.println(result);

//    boolean result = isPalindrometwo("level");
//    System.out.println(result);

//    int result = firstNegativeIndex(new int[] {3, -2, 7, -5});
//    System.out.println(result);

//    boolean result = isSorted(new int[] {1, 2, 2, 5});
//    System.out.println(result);

//    int result = countEven(new int[] {1, 3, 5});
//    System.out.println(result);

//    int result = sumAboveLimit(new int[] {100, 300}, 300);
//    System.out.println(result);
}
    // произведение двух чисел
//    int multiply(int a, int b){
//        return a * b;
//    }
    // максимум из двух чисел
//    int max (int a, int b){
//        if (a < b){
//            return b;
//        }else {
//            return a;
//        }
//    }

    // проверка четности
//    boolean isEven(int a) {
//        if (a % 2 == 0) {
//            return true;
//        } else {
//            return false;
//        }
//    }
    // сумма цифр
//    int sumDigit(int a) {
//        int sum = 0;
//        while (a > 0) {
//            int b = a % 10;
//            sum = sum + b;
//            a = a / 10;
//        }
//        return sum;
//    }

    // количество заданной буквы
//    int countLetter(String word, char letter){
//    int count = 0;
//    for(int i = 0; i < word.length(); i++){
//        if (word.charAt(i) == letter){
//            count++;
//        }
//    }
//        return count;
//    }


    // сумма элементов массива
//    int sumArray(int[] a){
//        int sum = 0;
//        for(int i = 0; i < a.length; i++ ){
//            sum = sum + a[i];
//        }
//        return sum;
//    }

    // количество положительных
//    int countPositive(int[] a){
//        int count = 0;
//        for(int i = 0; i < a.length; i++){
//            if(a[i] > 0){
//                count++;
//            }
//        }
//        return count;
//    }

    // есть ли число в массиве
//    boolean containsNumber(int[] a, int b){
//        boolean flag = false;
//        for(int i = 0; i < a.length; i++){
//            if(a[i] == b){
//                flag = true;
//                break;
//            }
//        }
//        return flag;
//    }

    // палиндром через флаг
//    boolean isPalindrome(String a){
//    boolean flag = true;
//    int last_index = a.length() - 1;
//    for (int i = 0; i < a.length() / 2; i++){
//        if(a.charAt(i) != a.charAt(last_index - i)){
//            flag = false;
//            break;
//        }
//    }
//    return flag;
//    }

    // палиндром через ранний return
//    boolean isPalindrometwo(String a) {
//        int last_index = a.length() - 1;
//        for (int i = 0; i < a.length() / 2; i++) {
//            if (a.charAt(i) != a.charAt(last_index - i)) {
//                return false;
//            }
//        }
//        return true;
//    }

    // индекс первого отрицательного
//    int firstNegativeIndex(int[] a){
//        for(int i = 0; i < a.length; i++){
//            if (a[i] < 0){
//                return i;
//            }
//        }
//        return -1;
//    }

    // проверка порядка массива
//    boolean isSorted(int[] a){
//        for(int i = 0; i < a.length - 1; i++){
//            if (a[i] > a[i + 1]){
//                return false;
//            }
//        }
//        return true;
//    }

    // количество четных через isEven
//    int countEven(int[] a){
//    int count = 0;
//        for(int i =0; i< a.length; i++){
//            if(isEven(a[i])){
//                count++;
//            }
//        }
//        return count;
//    }

    // сумма расходов выше лимита
//    int sumAboveLimit(int[] a, int b){
//    int sum = 0;
//        for(int i = 0; i < a.length; i++){
//            int c = a[i];
//            if (b < c) {
//                sum += a[i];
//            }
//        }
//        return sum;
//    }
