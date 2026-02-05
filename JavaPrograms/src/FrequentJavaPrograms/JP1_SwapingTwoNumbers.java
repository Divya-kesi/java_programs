package FrequentJavaPrograms;

public class JP1_SwapingTwoNumbers {

	public static void main(String[] args) {
		// Swapping of 2 numbers
        // Before swapping a=10, b=20
		// After swapping a=20, b=10
		
		//logic1 - Third variable
//		int a =10, b=20;
//		System.out.println("Before swapping values are  a= "+a+" ,b= "+b);
//		int t=a; //t=10
//		a=b;     //a=20
//		b=t;     //b=10
//		System.out.println("After swapping values are  a= "+a+" ,b= "+b);
		
		//logic2 - use '+' and '-' (without using third variable)
//		int a =10, b=20;
//		System.out.println("Before swapping values are  a= "+a+" ,b= "+b);
//		a = a+b;  // a=30
//		b = a-b;  // b=30-20=10
//		a = a-b;  // a=30-10=20
//		System.out.println("After swapping values are  a= "+a+" ,b= "+b);
		
		//logic3 - use '*' and '/'(without using third variable)
		//here 'a' and 'b' values should not be 'zero'
//		int a =10, b=20;
//		System.out.println("Before swapping values are  a= "+a+" ,b= "+b);
//		a = a*b; //a=10*20=200
//		b = a/b;   //b=200/20=10
//		a = a/b;    //a=200/10=20
//		System.out.println("After swapping values are  a= "+a+" ,b= "+b);
		
		//logic4 - use bitwise XOR (^)
//		int a =10, b=20;
//		System.out.println("Before swapping values are  a= "+a+" ,b= "+b);
//		a = a^b;   //a=10^20=30
//		b = a^b;   //b=30^20=10
//	    a = a^b;   //a=30^10=20
//		System.out.println("After swapping values are  a= "+a+" ,b= "+b);
		
		//logic5 - single statement
		int a =10, b=20;
		System.out.println("Before swapping values are  a= "+a+" ,b= "+b);
		b = a + b - (a = b);
		// it starts execution from right to left <------	
		// (a = b) here (a = 20)
		// b = a + b - (20)
		// b = 10 +20 - (20) = 30 - (20) = 10
		System.out.println("After swapping values are  a= "+a+" ,b= "+b);
		
		
		
		
		

	}

}
