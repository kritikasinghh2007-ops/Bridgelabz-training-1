import java.util.Scanner;
public class SumUntilZero
 {
    public static void main(String[]args)
	{
        Scanner sc = new Scanner(System.in);
        double total = 0.0;        
		double number;
        System.out.println("Enter number:");
        number = sc.nextDouble();
        while (number != 0) {
            total += number; 
            System.out.println("Current total: " + total);
			number =sc.nextDouble();
        }
        System.out.println("Final total sum = " + total);
    }
}