import java.util.Scanner;
public class Characters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] uniqueChars = findUniqueChars(text);

        System.out.println("Unique characters in the string:");
        for(char c : uniqueChars) {
            System.out.print(c + " ");
        }
    }
    public static int findLength(String text) {
        int count = 0;
        try {
            while(true) {
                text.charAt(count);
                count++;
            }
        } catch (Exception e) {}
        return count;
    }
    public static char[] findUniqueChars(String text) {
        int length = findLength(text);
        char[] temp = new char[length];
        int uniqueCount = 0;

        for(int i = 0; i < length; i++) {
            char current = text.charAt(i);
            boolean isUnique = true;

            for(int j = 0; j < uniqueCount; j++) {
                if(temp[j] == current) {
                    isUnique = false;
                    break;
                }
            }

            if(isUnique) {
                temp[uniqueCount] = current;
                uniqueCount++;
            }
        }

        char[] result = new char[uniqueCount];
        for(int i = 0; i < uniqueCount; i++) {
            result[i] = temp[i];
        }
return result;
    }
}