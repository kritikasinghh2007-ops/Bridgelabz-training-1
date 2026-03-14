import java.util.Scanner;
public class CharNested {
    public static String[] frequencyOfCharacters(String text) {
        char[] chars = text.toCharArray(); 
        int[] freq = new int[chars.length];  
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') continue;   
            freq[i] = 1;                     
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';         
                }
            }
        }
        String[] result = new String[chars.length];
        int k = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[k] = chars[i] + " -> " + freq[i];
                k++;
            }
        }
        String[] finalResult = new String[k];
        for (int i = 0; i < k; i++) {
            finalResult[i] = result[i];
        }
        return finalResult;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();
        String[] result = frequencyOfCharacters(text);
        System.out.println("\nCharacter Frequencies:");
        for (String r : result) {
            System.out.println(r);
        }
    }
}