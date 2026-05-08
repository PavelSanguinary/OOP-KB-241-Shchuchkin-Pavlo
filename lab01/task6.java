import java.util.Scanner;
        public class task6 {
    public static void main(String[] args){
        Scanner summa = new Scanner(System.in);
        System.out.println("Введіть сумму і кількість друзів:");
        int a = summa.nextInt();
        int b = summa.nextInt();
        int g = 0;
        if(a<=0 || b<0) {
            System.out.println("Помилкові дані");
        }
            else{
                g = a/b + (a/b / 10);
                System.out.println("Сума = "+g);
         }



    }
}