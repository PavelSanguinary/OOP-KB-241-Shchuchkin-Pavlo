import java.util.Scanner;
        public class task2 {
            public static void main(String[] args) {
                Scanner operation = new Scanner(System.in);
                System.out.println("введіть будь яке число");
                int num = operation.nextInt();
                num = num % 86400;
                int hour = num / 3600;
                int minuta = (num %3600) / 60;
                int sec = num % 60;
                System.out.printf("%d:%02d:%02d", hour, minuta, sec);
            }
}