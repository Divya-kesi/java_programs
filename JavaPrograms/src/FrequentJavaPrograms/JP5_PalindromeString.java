package FrequentJavaPrograms;

import java.util.Scanner;

public class JP5_PalindromeString {

	public static void main(String[] args) {
		// How to Check Given String is Palindrome or Not
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String: ");
		String str=sc.next();
		
		String original_string = str;
		String reverse = "";
		int length = str.length();
		for(int i=length-1;i>=0;i--)
		{
			reverse = reverse + str.charAt(i);
		}
		if(original_string.equals(reverse))
		{
			System.out.println(original_string + " is Palindrome String");
		}
		else
		{
			System.out.println(original_string + " is not Palindrome String");
		}
		
	}

}
