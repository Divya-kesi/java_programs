package FrequentJavaPrograms;

import java.util.Scanner;

public class JP13_Factorial_Of_A_Number {

	public static void main(String[] args) {
		//for loop - Ascending order 5!=1*2*3*4*5
//		int num=7;
//		long factorial=1; //sometimes factorial may be long , integer can't hold.
//		for(int i=1;i<=num;i++)
//		{
//			factorial = factorial * i;
//		}
//		System.out.println("Factorial of a number is : "+factorial);
		
		//for loop - Descending order 5!=5*4*3*2*1
//		int num=6;
//		long factorial=1;
//		for(int i=num;i>=1;i--)
//		{
//			factorial = factorial * i;
//		}
//		System.out.println("Factorial of a number is : "+factorial);
		
		//while loop
		 Scanner sc = new Scanner(System.in);
	        
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        
	        int factorial = 1;
	        int i = 1;

	        while (i <= num) {
	            factorial = factorial * i;
	            i++;
	        }

	        System.out.println("Factorial of " + num + " is: " + factorial);

		

	}

}
