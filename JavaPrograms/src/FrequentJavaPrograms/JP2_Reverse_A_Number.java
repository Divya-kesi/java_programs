package FrequentJavaPrograms;

import java.util.Scanner; //import scanner

public class JP2_Reverse_A_Number {

	public static void main(String[] args) {
		//input 1234 ; output 4321
	    // taking input from user.
		//logic1 - using algorithm
//		Scanner sc = new Scanner(System.in); // input from user
//		System.out.println("Enter a NUmber");
//		int num=sc.nextInt(); //1234
		
		// num%10 - gives the last digit - remainder 
		// num/10 - remove last digit ,print all remaining digits - quotient
//		int rev=0;
//		while( num != 0 ) //1234 //123 //12 //1 //0 (false)
//		{
//			rev = rev * 10 + num%10; //0*10 + 1234%10 = 0 + 4 = 4  //4*10 + 123%10 = 40 + 3 = 43 
//			//43*10 + 12%10 = 430+2= 432 // 432*10 + 1%10 = 4320+1 = 4321
//			num = num/10; // 1234/10 = 123 // 123/10 =12 // 12/10=1 // 1/10 =0
//		}
//		System.out.println("Reverse number is: "+ rev); 
		
		//logic2 - using StringBuffer class
//		Scanner sc = new Scanner(System.in); // input from user
//		System.out.println("Enter a NUmber");
//		int num=sc.nextInt();
//		StringBuffer rev; //this 'rev' variable is a 'StringBuffer' type
//		StringBuffer sb = new StringBuffer(String.valueOf(num)); //String.valueOf will convert our string into number, that is stored in 'sb'
//	    rev=sb.reverse();
//		System.out.println("Reverse number is: "+ rev); 
		
		
		//logic3 - Using StringBuilder class
//		Scanner sc = new Scanner(System.in); // input from user
//		System.out.println("Enter a NUmber");
//		int num=sc.nextInt();
//		StringBuilder sbl = new StringBuilder();
//		sbl.append(num); 
//		StringBuilder rev = sbl.reverse();
//		System.out.println("Reverse number is: "+ rev); 
		
		//logic4
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter a number: ");
        int number = scanner.nextInt();
        
        int reversed = 0;
        while (number != 0) 
        {
            int digit = number % 10; //gives the last digit - remainder
            reversed = reversed * 10 + digit;
            number /= 10; //remove last digit ,print all remaining digits - quotient
         }
         System.out.println("Reversed number: " + reversed);

	}

}
