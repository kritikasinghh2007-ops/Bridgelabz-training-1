import java.util.Scanner;
public class CalculatorSwitch
 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double first, second;
        String op;
        System.out.print("Enter first number: ");
        first = sc.nextDouble();
        System.out.print("Enter second number: ");
        second = sc.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        op = sc.next();
        double result = 0;
        switch (op) {
            case "+":
                result = first + second;
                System.out.println("Result: " + result);
                break;

            case "-":
                result = first - second;
                System.out.println("Result: " + result);
                break;

            case "*":
                result = first * second;
                System.out.println("Result: " + result);
                break;

            case "/":
                if (second != 0) {
                    result = first / second;
                    System.out.println("Result: " + result);
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                }
                break;

            default:
                System.out.println("Invalid Operator! Please use +, -, *, or /.");
        }
    }
}