// вызов метода и вывод результата
void main() {
//    int result = multiply(4, 6);
//    System.out.println(result);

    int result = max(3,8);
    System.out.println(result);

}
    // произведение двух чисел
//    int multiply(int a, int b){
//        return a * b;
//    }
    // максимум из двух чисел
    int max (int a, int b){
        if (a < b){
            return b;
        }else {
            return a;
        }
    }
