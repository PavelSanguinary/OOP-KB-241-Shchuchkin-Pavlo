import java.util.Scanner;
    public class task4 {
        public static void main(String[] args){
            Scanner kilk = new Scanner(System.in);
            System.out.println("Введіть кількість незнайомців:");
            int a = kilk.nextInt();
            kilk.nextLine();
            if (a<0){
                System.out.println("Від'ємне число!");
            }
            for(int i = 0; i < a; i++) {
                System.out.println("ведіть ім'я");
                String name = kilk.nextLine();
                System.out.println("Hello, " + name);

            }
        }
}