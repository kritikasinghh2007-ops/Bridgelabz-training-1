import java.util.Scanner;
public class vote
{
	public static void main(String[]args)
   {
	  
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter a number");
	  int age=sc.nextInt();
	  if(age>=18){
		  System.out.println("the person can vote");
	  }
	  else{
		  System.out.println("the person can`t vote");
	  }
	  
   }	
}