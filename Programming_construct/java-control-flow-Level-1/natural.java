import java.util.Scanner;
public class natural
{
public static void main(String []args)
  {
	Scanner sc = new Scanner(System.in);
		System.out.println(" enter a number");
		int number=sc.nextInt();
		int sum=0;
		if(number>0){
			
		System.out.println("is a natural number");
		for(int i=1;i<=number;i++){
			sum=sum+i;
		}
		}
		else{
			System.out.println("a natural number");
			
        }
		System.out.println(sum);
  }
}