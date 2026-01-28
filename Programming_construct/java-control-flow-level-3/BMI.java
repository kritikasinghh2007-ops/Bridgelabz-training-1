import java.util.Scanner;
public class BMI
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your weight in kilograms: ");
        double weight = sc.nextDouble();

        System.out.print("Enter your height in centimeters: ");
        double heightCm = sc.nextDouble();

        double heightM = heightCm / 100;

        double bmi = weight / (heightM * heightM);
        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi >= 18.5 && bmi < 24.9) {
            status = "Normal weight";
        } else if (bmi >= 25 && bmi < 29.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.println("\n--- BMI Report ---");
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Height: " + heightM + " m");
        System.out.println("BMI: " + String.format("%.2f", bmi));
        System.out.println("Status: " + status);
    }
}