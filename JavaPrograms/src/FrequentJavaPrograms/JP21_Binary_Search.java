package FrequentJavaPrograms;

import java.util.Arrays;

// key == mid 
// key > mid , L=mid+1
// key < mid , H=mid-1
public class JP21_Binary_Search {

	public static void main(String[] args) {
		//search an element in array using binary search
		
		//1 - Logic
//		int a[] = {1,2,3,4,5,6,7,8,9,10};   //Elements should be in sorted order.
//		
//		int key=1;
//		
//		int l=0; //array index starts from '0' so L=0
//		int h=a.length-1;  
//		
//		boolean flag = false;  //Element not found-false
//		
//		while(l<=h)   //lower value(L) less than or equal to higher value(H)
//		{
//			int mid=(l+h)/2;
//			
//			if(key == a[mid])
//			{
//				System.out.println("Element found");
//				flag=true; //element found-true
//				break;				
//			}
//			if(key > a[mid])
//			{
//				l=mid+1;				
//			}
//			if(key<a[mid]) 
//			{
//				h=mid-1;
//			}
//		}
//		
//		if(flag == false)
//		{
//			System.out.println("Element not found");
//		}
		
		//2 - using Arrays class , Binary search method (built-in methods)
		int a[] = {1,2,3,4,5,6,7,8,9,10};
		System.out.println(Arrays.binarySearch(a, 6));
		
		//3 - using array class (if array not sorted)
//		int a[] = {2,6,7,9,3,5,4,1,8,10};
//		
//		Arrays.sort(a);   //sort the array
//		System.out.println(Arrays.binarySearch(a, 4));   //(Array,key)
		
		
	}

}
