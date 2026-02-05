package FrequentJavaPrograms;

import java.util.Scanner;

//Prime Number
//Natural Number>1
//Only two factors 1 and itself
public class JP11_Prime_Number {

	public static void main(String[] args) {
		//1
//		int num = 17;
//		int count = 0;
//
//		if (num > 1) {
//			for (int i = 1; i <= num; i++) {
//				if (num % i == 0) {
//					count++;
//				}
//			}
//			if (count == 2) {
//				System.out.println("Prime Number");
//			} else {
//				System.out.println("Not a Prime number");
//			}
//
//		} else {
//			System.out.println("Not a Prime number");
//		}
		
		//2
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter a Number : ");
		int num = sc.nextInt();
		int count = 0;
		if(num>1)
		{
			for(int i=1;i<=num;i++)
			{
				if(num%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println("Prime Number");
			}
			else
			{
				System.out.println("Not a Prime Number");
			}
		}
		else
		{
			System.out.println("Not a Prime Number");
		}
		

	}

}
