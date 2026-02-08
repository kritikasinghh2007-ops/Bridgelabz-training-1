import java.util.Scanner;
public class Storenumber{
	public static void main(String []args){
		Scanner sc=new Scanner(System.in);
		double[] numbers=new double[10];
		double total=0.0;
		int index=0;
		while(true){
			System.out.println("enter number:");
			double num=sc.nextDouble();
			if(num<=0){
				break;
			}
			if(index==10){
				System.out.println("array limit(10)");
				break;
			}
			numbers[index]=num;
			index++;
		}
		System.out.println("\n numbers entered:");
		for(int i=0;i<index;i++){
			System.out.println(numbers[i]);
			total+=numbers[i];
		}
		System.out.println("\n sum of all numbers="+total);
	}
}