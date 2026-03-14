import java.util.Scanner;
public class Word {
    static String[] splitWords(String text) {
        String[] temp = new String[text.length()];
        int count = 0;
        String word = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch != ' ') word += ch;
            else if (!word.equals("")) {
                temp[count++] = word;
                word = "";
            }
        }
        if (!word.equals("")) temp[count++] = word;
        String[] result = new String[count];
        for (int i = 0; i < count; i++) result[i] = temp[i];
        return result;
    }
    static int findLength(String str) {
        int len = 0;
        try {
            while (true) {
                str.charAt(len);
                len++;
            }
        } catch (Exception e) {}
        return len;
    }static String[][] wordLengthArray(String[] words) {
        String[][] arr = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            arr[i][0] = words[i];
            arr[i][1] = String.valueOf(findLength(words[i]));}
        return arr;}
    static int[] findShortestLongest(String[][] arr) {
        int min = Integer.parseInt(arr[0][1]);
        int max = min;
        for (int i = 1; i < arr.length; i++) {
            int len = Integer.parseInt(arr[i][1]);
            if (len < min) min = len;
            if (len > max) max = len;
        }
        return new int[]{min, max};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String input = sc.nextLine();

        String[] words = splitWords(input);
        String[][] arr = wordLengthArray(words);

        System.out.println("\nWord\tLength");
        for (String[] row : arr) {
            System.out.println(row[0] + "\t" + Integer.parseInt(row[1]));
        } int[] result = findShortestLongest(arr);
        System.out.println("\nShortest length: " + result[0]);
        System.out.println("Longest length: " + result[1]);
    }
}