import java.util.Scanner;

public class LeapYearChecker {
    public static boolean isLeapYear(int year) {

        if (year < 1582) {
            return false;
        }

        // Condition b: Leap year rules
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        if (isLeapYear(year)) {
            System.out.println("Year " + year + " is a Leap Year.");
        } else {
            System.out.println("Year " + year + " is NOT a Leap Year.");
        }
    }
}