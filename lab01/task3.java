import java.util.Scanner;
    public class task3 {
            final static int password = 12345;
        public static void main(String[] args) {
            Scanner passwd = new Scanner(System.in);
            System.out.println("Введіть пароль: ");
            int parol = passwd.nextInt();
            if (parol == password)
            {
                System.out.println("Hello agent!");
            }
            else {
                System.out.println("Access denied");
            }
        }
}
