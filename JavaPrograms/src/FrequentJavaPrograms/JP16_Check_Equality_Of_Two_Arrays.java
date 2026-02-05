package FrequentJavaPrograms;

import java.util.Arrays;

public class JP16_Check_Equality_Of_Two_Arrays {

	public static void main(String[] args) {
		
		int a1[] = {1,2,9,8,5,7};
		int a2[] = {1,2,3,4,5};
		
		//1 - Using Arrays class
		//In Arrays class, we have equals method.
//		boolean status=Arrays.equals(a1, a2);   //returns T/F
//		
//		if(status==true)
//		{
//			System.out.println("Arrays are Equal");
//		}
//		else
//		{
//			System.out.println("Arrays are not Equal");
//		}
		
		//2 - logic
		Boolean status=true;
		if(a1.length == a2.length)    //length of two arrays same
		{
			//compare all elements
			for(int i=0;i<a1.length;i++)
			{
				if(a1[i] != a2[i])
				{
					status=false;
				}
			}		
		}
		else
		{
			status=false;
		}
		
		if(status == true)   //use == 
		{
			System.out.println("arrays are equal");
		}
		else
		{
			System.out.println("arrays are not equal");
		}
		
		

	}

}
