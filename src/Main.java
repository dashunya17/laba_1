import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите первое число :");
        Scanner N1 = new Scanner(System.in);
        int n1 = N1.nextInt();
        System.out.println("Введите второе число: ");
        Scanner N2 = new Scanner(System.in);
        int n2 = N2.nextInt();
        int result = n1*n2;
        int result1 = example_1(n1,n2);
        int result2 = example_2(n1,n2);
        int result3 = example_3(n1,n2);
        int result4 = example_4(n1,n2);
        int result5 = example_5(n1,n2);
        int result6 = example_6(n1,n2);
        System.out.println(n1+ " * " + n2 + " = "+ result);
        System.out.println("Первый метод: "+ result1);
        System.out.println("Второй метод: " + result2);
        System.out.println("Третий метод: " + result3);
        System.out.println("Четвертый метод: "+ result4);
        System.out.println("Пятый метод: " + result5);
        System.out.println("Шестой метод: "+ result6);
    }
    public static int example_1(int a, int b){
        if(a == 0|| b == 0){ //Проверка, что нет 0
            return 0 ;
        }
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1; // поиск отрицательных
        int A_a = Math.abs(a); // поиск модуля
        int B_b= Math.abs(b); // поиск модуля
        int rez = 0;
        for(int i =0; i < B_b; i++){ // цикл подсчета
            rez +=A_a;
        }
        return rez * sign; // возвращаем результата умноженный при необходимости на отрицательный элемент
    }
    public static int example_2(int a, int b){ // Уменьшение итераций
        if(a == 0|| b == 0){ //Проверка, что нет 0
            return 0 ;
        }
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1; // поиск отрицательных
        int A_a = Math.abs(a); // поиск модуля
        int B_b= Math.abs(b); // поиск модуля
        if(A_a< B_b){ // итерация, чтобы уменьшить кол-во действий
            int am = A_a;
            A_a = B_b;
            B_b = am;
        }
        int rez = 0;
        for(int i = 0; i< B_b; i ++){
            rez += A_a;
        }
        return  rez*sign;
    }
    public static int  example_3 (int a, int b){ //рекурсивное сложение
        if(b==0){return 0;} //если b= 0
        if(b>0){
            return a+ example_3(a,b-1); // если b положительное
        }
        return -example_3(a,-b); //если b отрицательное
    }
    public static int  example_4(int a, int b){ //Метод русского крестьянина
        if(a == 0|| b == 0){ //Проверка, что нет 0
            return 0 ;
        }
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1; // поиск отрицательных
        int A_a = Math.abs(a); // поиск модуля
        int B_b= Math.abs(b); // поиск модуля\
        int rez = 0;
        while (B_b > 0){ // Если b нечетное, добавляем a к результату
            if ((B_b& 1) == 1) {
                rez += A_a;
            }
            A_a <<= 1;// Удваиваем a и делим b пополам
            B_b>>= 1;
        }
        return  sign*rez;
    }
    public static int example_5(int a, int b){//метод с использование логарифмов
        if(a == 0|| b == 0){ //Проверка, что нет 0
            return 0 ;
        }
        int sign = ((a < 0) ^ (b < 0)) ? -1 : 1; // поиск отрицательных
        double rez = Math.log(Math.abs(a))+Math.log(Math.abs(b));
        return sign* (int) Math.round(Math.exp(rez));
    }
    public static int example_6(int a, int b){ //Метод использования деления
        if(a == 0|| b == 0){ //Проверка, что нет 0
            return 0 ;
        }
        return (int) (a / (1.0 / b));
    }
}