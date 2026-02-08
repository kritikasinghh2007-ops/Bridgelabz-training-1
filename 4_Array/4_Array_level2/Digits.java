import java.util.Scanner;
public class Digits{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        while (number != 0) {
            int digit = number % 10;
            number /= 10;            
            if (index == maxDigit) {
                break;
            }
            digits[index++] = digit;
        }
        int largest = Integer.MIN_VALUE;
        int secondLargest =Integer.MIN_VALUE;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("\nDigits stored in array:");
        for (int i = 0; i < index; i++) {
            System.out.print(digits[i] + " ");
        }
        System.out.println("\nLargest digit: " + largest);
		if(secondLargest==Integer.MIN_VALUE){
			System.out.println("Second largest digit(not available:all digits are same)");
		}else{
        System.out.println("Second largest digit: " + secondLargest);
    }
}
}