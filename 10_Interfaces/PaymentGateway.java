interface PaymentProcessor {
    void processPayment(double amount);
    default void refund(double amount) {
        System.out.println("Refund of $" + amount + " processed (default).");
    }
}
class PayPal implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("PayPal processed payment of $" + amount);
    }
}
class Stripe implements PaymentProcessor {
    public void processPayment(double amount) {
        System.out.println("Stripe processed payment of $" + amount);
    }
    @Override
    public void refund(double amount) {
        System.out.println("Stripe refunded $" + amount + " with custom logic.");
    }
}
import java.util.Scanner;
public class PaymentGateway {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PaymentProcessor paypal = new PayPal();
        PaymentProcessor stripe = new Stripe();
        int choice;
        do {
            System.out.println("\n--- Payment Gateway Integration ---");
            System.out.println("1. Pay with PayPal");
            System.out.println("2. Refund with PayPal");
            System.out.println("3. Pay with Stripe");
            System.out.println("4. Refund with Stripe");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double amt1 = sc.nextDouble();
                    paypal.processPayment(amt1);
                    break;
                case 2:
                    System.out.print("Enter refund amount: ");
                    double amt2 = sc.nextDouble();
                    paypal.refund(amt2); // uses default refund
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    double amt3 = sc.nextDouble();
                    stripe.processPayment(amt3);
                    break;
                case 4:
                    System.out.print("Enter refund amount: ");
                    double amt4 = sc.nextDouble();
                    stripe.refund(amt4); // custom refund
                    break;
                case 5:
                    System.out.println("Exiting Payment Gateway Integration...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}