import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner intext = new Scanner(System.in);
        System.out.println("Введіть текст: ");
        String text = intext.nextLine();
        System.out.println("Hello " + text);
    }
}