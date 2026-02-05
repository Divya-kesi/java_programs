package FrequentJavaPrograms;

import java.util.Arrays;
import java.util.Collections;

public class JP23_SortElementsInArrayUsingBuiltInMethods {

	public static void main(String[] args) {
		// Sort elements in array using built-in methods
		
		//Approach1
//		int a[]= {30,50,20,10,60};
		
//		System.out.println("Array elements before sorting: "+ Arrays.toString(a));
//		
//		//using parallelSort() method - sort in ascending order
		
//		Arrays.parallelSort(a);
//		System.out.println("Array elements after sorting: "+ Arrays.toString(a));
		
		//Approach 2
//		int a[]= {30,50,20,10,60};
//		System.out.println("Array elements before sorting: "+ Arrays.toString(a));
//		
//		//using sort() method - sort in ascending order
//		Arrays.sort(a);
//		System.out.println("Array elements after sorting: "+ Arrays.toString(a));
		
		
		//Approach3 -Sorting in Reverse or descending order
		Integer a[]= {30,50,20,10,60};
		System.out.println("Array elements before sorting: "+ Arrays.toString(a));
		Arrays.sort(a,Collections.reverseOrder());
		System.out.println("Array elements after sorting: "+ Arrays.toString(a));
		
		

	}

}
