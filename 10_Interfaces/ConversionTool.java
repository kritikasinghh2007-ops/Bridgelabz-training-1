import java.util.Scanner;
interface ConversionTool {
    static double kmToMiles(double km) {
        return km * 0.621371;
    }
    static double kgToLbs(double kg) {
        return kg * 2.20462; 
    }
}
public class UnitConversionTool {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Unit Conversion Tool ---");
            System.out.println("1. Convert Kilometers to Miles");
            System.out.println("2. Convert Kilograms to Pounds");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter distance in kilometers: ");
                    double km = sc.nextDouble();
                    double miles = ConversionTool.kmToMiles(km);
                    System.out.printf("%.2f km = %.2f miles%n", km, miles);
                    break;

                case 2:
                    System.out.print("Enter weight in kilograms: ");
                    double kg = sc.nextDouble();
                    double lbs = ConversionTool.kgToLbs(kg);
                    System.out.printf("%.2f kg = %.2f lbs%n", kg, lbs);
                    break;

                case 3:
                    System.out.println("Exiting Unit Conversion Tool...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 3);
    }
}