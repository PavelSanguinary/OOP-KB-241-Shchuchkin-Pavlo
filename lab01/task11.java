import java.util.Scanner;
public class task11 {
    public static void main(String[] args) {
        Scanner mas = new Scanner(System.in);
        int[] summa = new int[5];
        int a;
        System.out.println("Введіть 5 значень масива: ");
        for (int i = 0; i < 5; i++) {
            a = mas.nextInt();
            summa[i] = a;
        }


        System.out.println("Сума парних чисел: " + sum(summa));
    }
    public static int sum(int[] a){
        int b=0;
        for (int i = 0; i < 5; i++) {
            if (a[i] % 2 == 0) {
                b = b + a[i];
            }
        }
        return b;
    }
}