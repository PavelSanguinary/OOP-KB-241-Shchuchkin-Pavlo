import java.util.Scanner;
public class task8 {
    public static void main(String[] args){
                Scanner numb = new Scanner(System.in);
                System.out.println("Введіть послідовно числа: ");
                int a = numb.nextInt();
                int b=0;
                int ave = 0;
                while(a != 0){
                    ave = ave + a;
                    a = numb.nextInt();
                    b++;
                }
                System.out.println("Середнє значення = " + ave/b);
    }
}
