package FrequentJavaPrograms;

public class JP15_PrintEvenOddNumbers_from_an_Array {

	public static void main(String[] args) {
		//logic 1 - normal for loop
//		int a[] = { 2, 3, 4, 7, 9};
//		for(int i=0; i<a.length; i++)
//		{
//			if(a[i]%2==0)
//			{
//				System.out.println("Even numbers :"+a[i]);
//			}
//			else
//			{
//				System.out.println("Odd numbers :"+a[i]);
//			}
//		}
		
		//logic2- noraml for loop
//		int a[] = {2,3,4,5,6,7};
//		System.out.println("Even numbers in array ----------------");
//		for(int i=0;i<a.length;i++)
//		{
//			if(a[i]%2==0)
//			   System.out.println(a[i]);
//		}
//		System.out.println("Odd numbers in array -------------------");
//		for(int i=0;i<a.length;i++)
//		{
//			if(a[i]%2 != 0)
//				System.out.println(a[i]);
//		}
		
		//logic3 - enhanced for loop
		int a[] = {1,2,3,4,5,6,7,8,9};
		System.out.println("even numbers in array are :");
		for(int x:a)
		{
			if(x%2 == 0)
				System.out.println(x);
		}
		System.out.println("odd numbers in array are :");
		for(int x:a)
		{
			if(x%2 != 0)
				System.out.println(x);
		}
		

	}

}
