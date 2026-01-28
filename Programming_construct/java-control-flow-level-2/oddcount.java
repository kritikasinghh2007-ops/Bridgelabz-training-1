import java.util.Scanner;
public class oddcount
{
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=0;
		System.out.println("number is even");
		for(int i=0;i<=n;i++){
		if(i%2==0){
			System.out.println(i+"is even");}
		else{
			System.out.println(i+"is odd");
	      }
		}
	}
}