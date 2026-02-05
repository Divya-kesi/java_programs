package FrequentJavaPrograms;

import java.util.Scanner;

public class JP4_PalindromeNumber {

	public static void main(String[] args) {
		//palindrome logic - reverse a number and check reversed number is equal to original number.
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num = sc.nextInt();
		
		int orginal_number = num;
		int reverse_number = 0;
		while (num != 0)
		{
			int digit = num % 10;
			reverse_number = reverse_number * 10 + digit;
			num = num / 10; // num/=10
		}
          //System.out.println(reverse_number);
		if (orginal_number == reverse_number)
		{
			System.out.println(orginal_number + " is a Palindrome number ");
		}
		else
		{
			System.out.println(orginal_number + " is not a Palindrome number ");
		}
		

	}

}
