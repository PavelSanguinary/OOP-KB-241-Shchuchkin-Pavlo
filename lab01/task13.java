import java.util.Scanner;
public class task13 {
    public static int[] removeLocalMaxima(int[] a){
        int[] mas = new int[a.length];
        boolean proverka;
        int k=0;
        for(int i =0; i<a.length;i++) {
            proverka = false;
            if (i == 0) {
                if (a[i] > mas[i + 1]) {
                proverka = true;
                }
            } else if (i == a.length - 1) {
                if(a[i] > a[i-1]){
                    proverka = true;
                }
            } else {
                if (a[i] > a[i - 1] && a[i] > a[i + 1]){
                    proverka = true;
            }
        }
            if(proverka==false){
                mas[k] = a[i];
                k++;
            }
        }
        return mas;
    }
    public static void main(String[] args){
    int[] max = new int[6];
    int b;
    Scanner coma = new Scanner(System.in);
    System.out.println("Введіть начення для масиву: ");
    for(int i =0; i<max.length;i++){
        b = coma.nextInt();
        max[i] = b;
    }
    int[] result = removeLocalMaxima(max);
    for(int i = 0; i<max.length; i++) {
        if(result[i]!= 0)
        System.out.print(result[i] + " ");
    }
    }
}