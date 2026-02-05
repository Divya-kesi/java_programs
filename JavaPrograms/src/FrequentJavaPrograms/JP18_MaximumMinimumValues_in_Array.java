package FrequentJavaPrograms;

public class JP18_MaximumMinimumValues_in_Array {

	public static void main(String[] args) {
		// Find largest & lowest number in array (or) Maximum and minimum values in a array.
//		int a[]= {50,30,40,20,60};
		
		//maximum value in array
//		int max=a[0];  //50
//		
//		for(int i=1;i<a.length;i++)
//		{
//			if(a[i]>max)  //30>50(F) 40>50(F)  20>30(F) 60>50(T)
//			{
//				max=a[i];  //60
//			}
//		}
//		System.out.println("Maximum element in array is: "+max);
		
		//minimum value in array
		int a[]= {50,30,40,20,60};
		int min = a[0];  //50
		for(int i=1;i<a.length;i++) //i=1 2 3 4 
		{
			if(a[i]<min) // 30<50(T) 40<30(F) 20<30(T) 20<60(F)
			{
				min = a[i]; //30 20
			}
		}
		System.out.println("Minimum element in array is: "+min);

	}

}
