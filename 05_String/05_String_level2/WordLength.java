import java.util.Scanner;
public class WordLength{
    public static String[] splitWords(String text) {
        String[] words = new String[text.length()];
        int wordCount = 0;
        String currentWord = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                currentWord += ch;
            } else {
                if (!currentWord.equals("")) {
                    words[wordCount++] = currentWord;
                    currentWord = "";
                }
            }
        }
        if (!currentWord.equals("")) {
            words[wordCount++] = currentWord;
        }
        String[] result = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            result[i] = words[i];
        }
        return result;
    }
    public static int findLength(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (Exception e) {
        }
        return count;
    }
    public static String[][] wordLengthArray(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a line of text:");
        String input = sc.nextLine();

        String[] words = splitWords(input);
        String[][] wordLength2D = wordLengthArray(words);

        System.out.println("\nWord\tLength");
        System.out.println("----------------");
        for (int i = 0; i < wordLength2D.length; i++) {
            int length = Integer.parseInt(wordLength2D[i][1]);
            System.out.println(wordLength2D[i][0] + "\t" + length);
   }
    }
}