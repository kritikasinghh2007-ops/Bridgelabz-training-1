import java.util.Scanner;

public class multiplication2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number to print its multiplication table: ");
        int number = sc.nextInt();

        if(number<6||number>9){
			System.out.println("enter number between 6 and 9");
			return;
		}
		int [] multiplicationresult=new int[10];
		for(int i=1;i<=10;i++){
			multiplicationresult[i-1]=number*i;
		}
		System.out.println("Multiplication table of"+number+":");
		for(int i=1;i<=10;i++){
			System.out.println(number+"*"+i+"="+multiplicationresult[i-1]);
		}
    }
}