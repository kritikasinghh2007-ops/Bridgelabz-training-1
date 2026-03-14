import java.util.Scanner;
public class StudentScorecard {
    public static int[][] inputMarks(int students) {
        Scanner sc = new Scanner(System.in);
        int[][] marks = new int[students][3];
        for (int i = 0; i < students; i++) {
            System.out.println("\nEnter marks for Student " + (i + 1));
            System.out.print("Physics: ");
            marks[i][0] = sc.nextInt();
            System.out.print("Chemistry: ");
            marks[i][1] = sc.nextInt();
            System.out.print("Maths: ");
            marks[i][2] = sc.nextInt();
        }
        return marks;
    }
    public static double[][] calculateResult(int[][] marks) {
        int students = marks.length;
        double[][] result = new double[students][3]; 
        for (int i = 0; i < students; i++) {
            int total = marks[i][0] + marks[i][1] + marks[i][2];
            double avg = total / 3.0;
            double percent = Math.round(avg * 100.0) / 100.0;
            result[i][0] = total;
            result[i][1] = avg;
            result[i][2] = percent;
        }
        return result;
    }
    public static char getGrade(double percent) {
        if (percent >= 80) return 'A';
        else if (percent >= 70) return 'B';
        else if (percent >= 60) return 'C';
        else if (percent >= 50) return 'D';
        else if (percent >= 40) return 'E';
        else return 'R';
    }
    public static void display(int[][] marks, double[][] result) {
        System.out.println("\n--------------------------------------------------------------");
        System.out.println("Stu\tPhy\tChem\tMath\tTotal\tAvg\t%\tGrade");
        System.out.println("--------------------------------------------------------------");
        for (int i = 0; i < marks.length; i++) {
            char grade = getGrade(result[i][2]);
            System.out.printf("%d\t%d\t%d\t%d\t%.0f\t%.2f\t%.2f\t%c\n",
                    (i + 1),
                    marks[i][0],
                    marks[i][1],
                    marks[i][2],
                    result[i][0],
                    result[i][1],
                    result[i][2],
                    grade);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int students = sc.nextInt();
        int[][] marks = inputMarks(students);
        double[][] result = calculateResult(marks);
        display(marks, result);
    }
}