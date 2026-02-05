package FrequentJavaPrograms;

import java.util.Scanner;

public class JP6_CountNumberOfDigitsIn_a_Number {

	public static void main(String[] args) {
		//logic 1
//	   Scanner sc = new Scanner(System.in);
//	   System.out.println("Enter a number: ");
//	   int num = sc.nextInt();
//	   
//	   int count = 0;
//	   while(num != 0)
//		   {
//		      int digit = num % 10;
//		      count++;
//		      num = num / 10;
//		      
//		   }
//	   System.out.println("Number of digits is : "+ count);
		
		//logic2
		int num = 223456;
		int count=0;
		while( num > 0)
		{
			num = num/10;  //1 divided by 10 is 0.1 but num is integer, decimal part is discarded.
			count++;
		}
		System.out.println("number of digits in a number: "+ count);
	   
	   }

}
