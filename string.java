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
    String word = sc.next();
    int count = 0;
    for(int i = 0; i < word.length(); i++){
        char letter = word.charAt(i);
        if (letter == 'a' || letter == 'e' || letter == 'i'
                || letter == 'o' || letter == 'u') {
            count++;
        }
    }
    System.out.print(count);
}
