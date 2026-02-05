package FrequentJavaPrograms;

import java.util.Scanner;

public class JP7_CountNumberOfEven_OddDigits_in_a_Number {

	public static void main(String[] args) {
		// logic 1
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		int odd_count =0;
		int even_count =0;
		while (num != 0) //num>0
		{
			int digit = num % 10;
			if(digit%2 == 0)
			{
				even_count++;
			}
			else
			{
				odd_count++;
			}
			num = num/10;
		}
		System.out.println("Even digits: " + even_count +" Odd digits: "+ odd_count);
	}

}
