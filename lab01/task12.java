import java.util.Scanner;

public class task12 {
    public static boolean[] getSumCheckArray(int[] a) {
        boolean[] sum = new boolean[a.length];
        sum[0] = false;
        sum[1] = false;
        for (int i = 2; i < a.length; i++) {
            if (a[i] == a[i - 1] + a[i - 2]) {
                sum[i] = true;
            } else {
                sum[i] = false;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] suma = new int[8];
        int a;
        Scanner mas = new Scanner(System.in);
        System.out.println("Введіть дані для масиву: ");
        for (int i=0;i< suma.length;i++) {
            a = mas.nextInt();
            suma[i] = a;
        }
        boolean[] result = getSumCheckArray(suma);
        for(int i=0;i< suma.length;i++){
            System.out.print(result[i] + " ");
        }

    }


}