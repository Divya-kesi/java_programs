package FrequentJavaPrograms;

import java.util.Scanner;

public class JP8_CountSumOfDigits_in_a_Number {

	public static void main(String[] args) {
		// logic1
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int num = sc.nextInt();
		
		int sum = 0;
		while (num > 0)
		{
			int digit = num%10;
			sum = sum + digit;  // sum = sum + num%10
			num = num/10;
		}
		System.out.println("Sum of digits : "+sum);
	}

}
