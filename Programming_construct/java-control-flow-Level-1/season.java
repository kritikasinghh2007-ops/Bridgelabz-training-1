import java.util.Scanner;
public class season 
{
    public static void main(String[] args) 
	{
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter month (1-12): ");
        int month = scanner.nextInt();
        System.out.print("Enter day (1-31): ");
        int day = scanner.nextInt();
        if ((month == 3 && day >= 20 && day <= 31) ||   // March 20–31
            (month == 4 && day >= 1 && day <= 30) ||    // April
            (month == 5 && day >= 1 && day <= 31) ||    // May
            (month == 6 && day >= 1 && day <= 20)) {    // June 1–20
            System.out.println("spring season");
        }
           else{
            System.out.println("Not a Spring Season");
        }
    }
}