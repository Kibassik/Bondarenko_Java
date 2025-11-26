import java.util.Scanner;

public class Test1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое целое число:");
        int a = scanner.nextInt();
        System.out.print("Введите второе целое число:");
        int b = scanner.nextInt();
        if (a > b) {
            System.out.println("a > b: " + a + " > " + b);
        } else if (a < b) {
            System.out.println("a < b: " + a + " < " + b);
        } else {
            System.out.println("a = b: " + a + " = " + b);
        }
        System.out.println("a + b: " + (a + b));
        System.out.println("a - b: " + (a - b));
        System.out.println("a + b: " + (a / b));
    }
}