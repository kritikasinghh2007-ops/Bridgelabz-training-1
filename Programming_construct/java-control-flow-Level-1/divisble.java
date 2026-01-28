import java.util.Scanner;
public class divisble
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int number=sc.nextInt();
		if(number%5==0){
			System.out.println("true");
		}
		else{
			System.out.println("false");
		}
	}
}