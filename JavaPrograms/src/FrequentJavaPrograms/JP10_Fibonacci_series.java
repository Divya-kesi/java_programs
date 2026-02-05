package FrequentJavaPrograms;

public class JP10_Fibonacci_series {

	public static void main(String[] args) {
		
		//1
//		int n1=0, n2=1, sum=0;
//		System.out.print(n1+" "+n2);
//		for(int i=2;i<10;i++)
//		{
//			sum=n1+n2;
//			System.out.print(" "+sum);
//			n1=n2;
//			n2=sum;
//		}
		
		//2
		int n1=0, n2=1, sum=0;
		System.out.print(n1+" "+n2);
		for(int i=0;i<10;i++)  //you can start from 0,1, or any number.
		{
			sum=n1+n2;
			System.out.print(" "+sum);
			n1=n2;
			n2=sum;
		}
		
		
		

	}

}
