import java.util.Scanner;
public class BMI2D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of persons: ");
        int number = sc.nextInt();
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];
        for (int i = 0; i < number; i++) {
            System.out.println("Enter details for Person " + (i + 1));

            double w;
            do {
                System.out.print("Weight (kg): ");
                w = sc.nextDouble();
                if (w <= 0) {
                    System.out.println("Please enter a positive value for weight.");
                }
            } while (w <= 0);

            double h;
            do {
                System.out.print("Height (m): ");
                h = sc.nextDouble();
                if (h <= 0) {
                    System.out.println("Please enter a positive value for height.");
                }
            } while (h <= 0);

            personData[i][0] = w;
            personData[i][1] = h;
        }
        for (int i = 0; i < number; i++) {
            double w = personData[i][0];
            double h = personData[i][1];
            double bmi = w / (h * h);
            personData[i][2] = bmi;

            if (bmi < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (bmi >= 18.5 && bmi < 24.9) {
                weightStatus[i] = "Normal weight";
            } else if (bmi >= 25 && bmi < 29.9) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }
        System.out.println("\n--- BMI Report ---");
        for(int i=0;i<number;i++){
			System.out.println("Person"+(i+1)+":");
			System.out.println("Height"+personData[i][1]+"m");
			System.out.println("Weight"+personData[i][0]+"kg");
			System.out.println("bmi"+String.format("%.2f",personData[i][2]));
			System.out.println("Ststus:"+weightStatus[i]);
			System.out.println();
		}
	}
}