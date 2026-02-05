package FrequentJavaPrograms;

public class JP14_FindSum_of_Elements_inArray {

	public static void main(String[] args) {
		// logic1 - normal for loop
//		int a[] = {10,20,30,40,50};
//		int sum = 0;
//		for(int i=0; i<a.length ;i++) //i<5 //i<=a.length-1  (i<=4)
//		{
//			sum = sum + a[i]; //10+20+30+40+50 
//		}
//		System.out.println("Sum of elements in Array: "+sum);  //150

		
		//logic 2 - enhanced for loop
		int a[] = {10,20,30,40,50};
		int sum = 0;
		for(int x : a)  // x is variable, a is array variable.
		{
			sum = sum + x;
		}
		System.out.println("Sum of elements in Array: "+sum);
	}

}
