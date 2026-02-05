package FrequentJavaPrograms;

import java.util.Scanner;

public class JP9_Largest_Of_3_Numbers {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter first number : ");
		int a = sc.nextInt();
		
		System.out.println("Enter second number : ");
		int b = sc.nextInt();
		
		System.out.println("Enter third number : ");
		int c = sc.nextInt();
		
		//1
//		if(a>b && a>c)
//		{
//			System.out.println(a+" is Largest Number");
//		}
//		else if(b>a && b>c)
//		{
//			System.out.println(b+" is Largest Number");
//		}
//		else
//		{
//			System.out.println(c+" is Largest Number");
//		}
		
		//2 - Using Ternary Operator ? :
//		int largest1 = a>b?a:b;                            //largest of a & b
//		int largest2 = c>largest1?c:largest1;              //largest of c & largest1
//		System.out.println(largest2 + "is largest number");
		
        //3
		int largest = c > (a>b?a:b) ? c : (a>b?a:b);
		System.out.println(largest + " is largest number");
		

	}

}
