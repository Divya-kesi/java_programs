package FrequentJavaPrograms;

import java.util.Arrays;

public class JP22_SortElementsInArray_BubbleSort {

	public static void main(String[] args) {
		// Sorting of Elements in Array using Bubble Sort 
		
		int a[]= {4,2,1,5,3}; // Initialize the array
		System.out.println("Array before sorting: "+ Arrays.toString(a));
		
		int n=a.length;  //length of an array //5
		//Outer loop for the number of passes (n-1 passes) = 5-1 = 4 passes
		for(int i=0; i<n-1; i++)
		{
			 // Inner loop for comparing adjacent elements
			for(int j=0; j<n-1 ; j++)
			{
				// If the current element is greater than the next element
				if(a[j]>a[j+1])
				{
					// Swap the elements
					int temp=a[j]; // Store the current element in a temporary variable
					a[j]=a[j+1]; // Assign the next element to the current position
					a[j+1]=temp; // Assign the temporary variable (original current) to the next position
				}
			}
		
		
		}
		System.out.println("Array after sorting: "+ Arrays.toString(a));


	}

}
