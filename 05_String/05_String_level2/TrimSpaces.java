import java.util.Scanner;
public class TrimSpaces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with spaces: ");
        String input = sc.nextLine();
        int start = 0;
        int end = input.length() - 1;
        while (start < input.length() && input.charAt(start) == ' ') {
            start++;
        }
        while (end >= 0 && input.charAt(end) == ' ') {
            end--;
        }
        String trimmed;
        if (start <= end) {
            trimmed = input.substring(start, end + 1);
        } else {
            trimmed = "";
        }
        System.out.println("Original string: \"" + input + "\"");
        System.out.println("Trimmed string: \"" + trimmed + "\"");
    }
}