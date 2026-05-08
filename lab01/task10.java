import java.util.Scanner;
public class task10{
    public static void main(String[] args){
        Scanner bez = new Scanner(System.in);
        int[] numbers = new int[5];
        int a;

        for(int i = 0; i<5; i++){
            a = bez.nextInt();
            numbers[i]=a;
        }


        System.out.println("Max = " + max(numbers));
    }
    public static int max(int[] a){
      int b = a[0];
        for(int i =0; i<5; i++){
            if(a[i]>b){
                b=a[i];
            }
        }
        return b;
    }
}
