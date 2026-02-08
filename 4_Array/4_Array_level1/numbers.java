import java.util.Scanner;

public class numbers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numbers = new int[5];
        System.out.println("Enter the numbers:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }
        for (int i = 0; i < numbers.length; i++) {
            int num = numbers[i];
			if(num>0){
            if (num%2==0) {
                System.out.println("number"+num+"positive and even");
            }else{
			System.out.println("number"+num+"positive and odd");}
			}else if (num<0) {
                System.out.println("number" + num+"negative");
            } else {
                System.out.println("number"+num+"zero");
            }
        }
		int first=numbers[0];
		int last=numbers[numbers.length-1];
		System.out.println("\n comparison of first and last element");
		if(first==last){
			System.out.println("first element ("+first+")is equal to last element");
		}else if(first>last){
			System.out.println("first element("+first+")is greater than last element");	
			}else{
				System.out.println("first element("+first+")is less than last element");
			}
    }
	
}