import java.util.Scanner;

public class task7{
    public static void main(String[] args){
        Scanner numb = new Scanner(System.in);
        System.out.println("Введіть послідовно числа: ");
        int a = numb.nextInt();
        int b = a;

        while(a != 0){
            if(a>b){
                b = a;
            }
            a = numb.nextInt();
        }
        System.out.println("Найбільше число = " + b);
    }
}