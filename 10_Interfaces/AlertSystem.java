import java.util.Scanner;
import java.util.function.Predicate;

public class AlertSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double threshold = 40.0; 
        Predicate<Double> isHighTemp = temp -> temp > threshold;

        int choice;
        do {
            System.out.println("\n--- Temperature Alert System ---");
            System.out.println("1. Enter Temperature");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter current temperature: ");
                    double temp = sc.nextDouble();

                    if (isHighTemp.test(temp)) {
                        System.out.println("ALERT: Temperature crossed threshold (" + threshold + "°C)!");
                    } else {
                        System.out.println("Temperature is within safe range.");
                    }
                    break;

                case 2:
                    System.out.println("Exiting Temperature Alert System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 2);
    }
}