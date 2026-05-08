import java.util.Scanner;
public class task5 {
    public static void main(String[] args){
        Scanner kilk = new Scanner(System.in);
        System.out.println("Введіть дані (формат Ч Ч Ч:");
        int a = kilk.nextInt();
        int b = kilk.nextInt();
        int h = kilk.nextInt();
        if (a<0 || b<0 || h<0){
            System.out.println("Від'ємне число!");
        }
        int g = 0;
        int k =0;
        if (a-b == 0 || a-b < 0){
            System.out.println("Impossible");
        }
        else {
            while (g < h) {
                g = a - b + g;
                k++;
                if (g >= h) {
                    break;
                }
            }
            System.out.println("Равлик забереться на дерево через - " + k);
        }
    }
}