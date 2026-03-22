import java.util.Scanner;
import java.util.function.Function;

public class StringLengthChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your message: ");
        String message = sc.nextLine();
        System.out.print("Enter character limit: ");
        int limit = sc.nextInt();
        Function<String, Integer> lengthFunction = str -> str.length();
        int length = lengthFunction.apply(message);
        System.out.println("\n--- String Length Report ---");
        System.out.printf("%-20s : %d%n", "Message Length", length);
        System.out.printf("%-20s : %d%n", "Character Limit", limit);
        if (length > limit) {
            System.out.println("Result    : Message exceeds the limit!");
        } else {
            System.out.println("Result    : Message is within the limit.");
        }
    }
}