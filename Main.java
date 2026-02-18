import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число a:");
        int a = scanner.nextInt();

        System.out.println("Введите число b:");
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println("a > b");
        }
        if (a < b) {
            System.out.println("a < b");
        }
        if (a == b) {
            System.out.println("a = b");
        }

        System.out.println("Сложение: " + a + " + " + b + " = " + (a + b));
        System.out.println("Вычитание: " + a + " - " + b + " = " + (a - b));
        System.out.println("Деление: " + a + " / " + b + " = " + ((float)a / b));
        System.out.println("Умножение: " + a + " * " + b + " = " + (a * b));

        scanner.close();
    }
}