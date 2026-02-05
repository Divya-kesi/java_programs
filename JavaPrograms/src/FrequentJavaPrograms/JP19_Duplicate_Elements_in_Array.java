package FrequentJavaPrograms;

import java.util.HashSet;

public class JP19_Duplicate_Elements_in_Array {

	public static void main(String[] args) {
		
		//1 - logic
//		String arr[] = {"java","python","C+","C#","java"};
//		
//		boolean flag=false;  //no duplicates
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=i+1;j<arr.length;j++)
//			{
//				if(arr[i] == arr[j])
//				{
//					System.out.println("Found Duplicate element : "+arr[i]);
//					flag=true;
//				}
//			}
//		}
//		if(flag==false)
//		{
//			System.out.println("No duplicate elements");
//		}
		
		//2 - using HashSet in collections
		HashSet<String> lang = new HashSet();
		
//		System.out.println(lang.add("java"));
//		System.out.println(lang.add("python"));
//		System.out.println(lang.add("java"));
		
		String a[] = {"java","python","C+","C#","javascript","java"};
		
		boolean flag=false;
		
		for(String l:a) //enhanced for loop
		{
			if(lang.add(l)==false)
			{
				System.out.println("Found Duplicate element : " +l);
				flag=true;
			}
		}
		if(flag==false)
		{
			System.out.println("No duplicate elements");
		}
		
		

	}

}
