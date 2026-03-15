import java.util.Scanner;
import java.util.Random;

public class FootballTeamHeights {
    public static int calculateSum(int[] heights) {
        int sum = 0;
        for (int h : heights) {
            sum += h;
        }
        return sum;
    }
    public static double calculateMean(int[] heights) {
        return (double) calculateSum(heights) / heights.length;
    }
    public static int findShortest(int[] heights) {
        int min = heights[0];
        for (int h : heights) {
            if (h < min) {
                min = h;
            }
        }
        return min;
    }
    public static int findTallest(int[] heights) {
        int max = heights[0];
        for (int h : heights) {
            if (h > max) {
                max = h;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int[] heights = new int[11];

        System.out.println("Enter 1 to input heights manually, or 2 to generate random heights:");
        int choice = sc.nextInt();

        if (choice == 1) {
            System.out.println("Enter heights of 11 players (in cms):");
            for (int i = 0; i < heights.length; i++) {
                heights[i] = sc.nextInt();
            }
        } else {
            System.out.println("Randomly generated heights of players:");
            for (int i = 0; i < heights.length; i++) {
                heights[i] = rand.nextInt(101) + 150; // range 150–250
                System.out.println("Player " + (i + 1) + ": " + heights[i] + " cms");
            }
        }

        int shortest = findShortest(heights);
        int tallest = findTallest(heights);
        double mean = calculateMean(heights);

        System.out.println("\nResults:");
        System.out.println("Shortest height: " + shortest + " cms");
        System.out.println("Tallest height: " + tallest + " cms");
        System.out.println("Mean height: " + mean + " cms");
    }
}