import java.util.Scanner;
public class Array {
    public static char[] customToCharArray(String text) {
        char[] result = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            result[i] = text.charAt(i);
        }
        return result;
    }
    public static boolean compareArrays(char[] arr1, char[] arr2) {
        if (arr1.length != arr2.length) return false;
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.next();
        char[] customChars = customToCharArray(text);
        char[] builtInChars = text.toCharArray();
        boolean same = compareArrays(customChars, builtInChars);
        System.out.println("\nCharacters using custom method:");
        for (char c : customChars) {
            System.out.print(c + " ");
        }
        System.out.println("\nCharacters using toCharArray():");
        for (char c : builtInChars) {
            System.out.print(c + " ");
        }
        System.out.println("\nAre both arrays same? " + same);
    }
}