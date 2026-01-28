import java.util.Scanner;

public class remark
 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Physics marks: ");
        float physics = sc.nextFloat();

        System.out.print("Enter Chemistry marks: ");
        float chemistry = sc.nextFloat();

        System.out.print("Enter Maths marks: ");
        float maths = sc.nextFloat();
        float total = physics + chemistry + maths;
        float percentage = total / 3;

        System.out.println("\nAverage Marks: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4, above agency-normalized standards");
        } 
        else if (percentage >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3, at agency-normalized standards");
        } 
        else if (percentage >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2, below but approaching agency-normalized standards");
        } 
        else if (percentage >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1, well below agency-normalized standards");
        } 
        else if (percentage >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1, too below agency-normalized standards");
        } 
        else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }
    }
}