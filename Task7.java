import java.util.Scanner;

public class Task7 {

    interface Operation {
        double apply(double a, double b);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();

        Operation add = (a, b) -> a + b;
        Operation subtract = (a, b) -> a - b;
        Operation multiply = (a, b) -> a * b;
        Operation divide = (a, b) -> b == 0 ? Double.NaN : a / b;

        System.out.println("Addition: " + add.apply(num1, num2));
        System.out.println("Subtraction: " + subtract.apply(num1, num2));
        System.out.println("Multiplication: " + multiply.apply(num1, num2));
        System.out.println("Division: " + divide.apply(num1, num2));

        scanner.close();
    }
}
