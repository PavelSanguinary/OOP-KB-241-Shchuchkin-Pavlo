import java.util.Scanner;
import java.lang.Math;
public class task9{
    public static void main(String[] args){
        Scanner riv = new Scanner(System.in);
        System.out.println("Введіть значення для a,b,c: ");
        int a = riv.nextInt();
        int b = riv.nextInt();
        int c = riv.nextInt();
        if(a == 0){
            System.out.println("а не повинне бути менше 0");
        }
        else {
            int d = b * b - (4 * a * c);
            double kor = Math.sqrt(d);
            double one = (-b - kor) / (2 * a);
            double two = (-b + kor) / (2 * a);
            if (Double.isNaN(one)|| Double.isNaN(two)) {
                System.out.println("no roots");
            }
            else {
                System.out.println("Рішення: x1 = " + one + " x2 = " + two);
            }
        }
    }
}