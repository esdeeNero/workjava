import java.util.Scanner;
void main() {
    Scanner sc = new Scanner(System.in);
    // длина, первый и последний символ
//    String word = sc.next();
//    int last_index = word.length() - 1;
//    System.out.println(word.length());
//    System.out.println(word.charAt(0));
//    System.out.println(word.charAt(last_index));

    // каждый символ с новой строки
//    String word = sc.next();
//    for(int i = 0; i < word.length(); i++){
//        System.out.println(word.charAt(i));
//    }
    // количество букв a
//    String word = sc.next();
//    int count = 0;
//    for(int i = 0; i < word.length(); i++){
//        if (word.charAt(i) == 'a'){
//            count++;
//        }
//    }
//    System.out.print(count);

    // слово в обратном порядке
//    String word = sc.next();
//    for(int i = word.length() - 1; i >= 0 ; i--){
//        System.out.print(word.charAt(i));
//    }

    // проверка на палиндром
//    String word = sc.next();
//    int last_index = word.length() - 1;
//    boolean palindome = true;
//    for(int i = 0; i < word.length() / 2; i++) {
//        if (word.charAt(i) != word.charAt(last_index - i)) {
//            palindome = false;
//            break;
//        }
//    }
//        if (palindome == false){
//            System.out.print("NO");
//        }else {
//            System.out.print("YES");
//        }

    // количество гласных
//    String word = sc.next();
//    int count = 0;
//    for(int i = 0; i < word.length(); i++){
//        char letter = word.charAt(i);
//        if (letter == 'a' || letter == 'e' || letter == 'i'
//                || letter == 'o' || letter == 'u') {
//            count++;
//        }
//    }
//    System.out.print(count);

    // одинаковые соседние символы
//    String word = sc.next();
//    int count = 0;
//    for(int i = 0; i < word.length() - 1; i++){
//        if (word.charAt(i) == word.charAt(i + 1)) {
//            count++;
//        }
//        }
//    System.out.print(count);

    // индекс первой буквы a
//    String word = sc.next();
//    int index = -1;
//    for (int i = 0; i < word.length(); i++) {
//        char letter = word.charAt(i);
//        if (letter == 'a') {
//            index = i;
//            break;
//        }
//    }
//    System.out.print(index);
    // замена a на звездочку
//    String word = sc.next();
//    String repl = "";
//    repl = word.replace("a", "*");
//    System.out.print(repl);

    // сравнение двух слов
//    String word = sc.next();
//    String second = sc.next();
//    if (word.equals(second)){
//        System.out.print("YES");
//    }else {
//        System.out.print("NO");
//    }

    // начинается ли слово с java
//    String word = sc.next();
//    if (word.startsWith("java")){
//        System.out.print("YES");
//    }else {
//        System.out.print("NO");
//    }

    // поиск подстроки
//    String word = sc.next();
//    String second = sc.next();
//    if (word.contains(second)){
//        System.out.print("YES");
//    }else {
//        System.out.print("NO");
//    }

    // часть слова по индексам
//    String word = sc.next();
//    int start = sc.nextInt();
//    int end = sc.nextInt();
//    String a = word.substring(start, end);
//    System.out.print(a);

    // убрать первый и последний символ
//    String word = sc.next();
//    int first = 1;
//    int second = word.length() - 1;
//    String newletter = word.substring(first,second);
//    System.out.print(newletter);

    // сравнение без учета регистра
//    String word = sc.next();
//    String second = sc.next();
//    if (word.equalsIgnoreCase(second)){
//        System.out.print("YES");
//    }else {
//        System.out.print("NO");
//    }

    // самая длинная серия одинаковых символов
//    String word = sc.next();
//    int current = 1;
//    int best = 1;
//    for(int i = 0; i < word.length() - 1; i++) {
//        if (word.charAt(i) == word.charAt(i + 1)) {
//            current++;
//        } else {
//            current = 1;
//        }
//        if (current > best) {
//            best = current;
//        }
//    }
//    System.out.print(best);

    // количество несовпадающих симметричных пар
    String word = sc.next();
    int count = 0;
    for(int i = 0; i < word.length() / 2; i++){
        char letter = word.charAt(i);
        if ( letter != word.charAt(word.length() - 1 - i)){
            count++;
        }
    }
    System.out.print(count);
}

