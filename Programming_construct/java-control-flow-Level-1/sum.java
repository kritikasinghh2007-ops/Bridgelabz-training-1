import java.util.Scanner;
public class sum 
{
    public static void main(String[]args) 
	{
        Scanner sc= new Scanner(System.in);
        double total = 0.0; 
        System.out.println("Enter a number:");
        while (true) {
            double number = sc.nextDouble();
            if (number <= 0) {
                break; 
            }
            total += number; 
            System.out.println("Current total: " + total);
        }
        System.out.println("Final total sum = " + total);
    }
}