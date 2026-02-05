package FrequentJavaPrograms;

public class JP17_Find_Missing_Number_in_an_Array {

	public static void main(String[] args) {
		// find missing number in array
		
		//array should not have duplicates
		//array no need to be in sorted order
		//the values in array should be in range.
		//there should be only one missing number
		
		int a[]= {1,2,4,5};  //range 1 to 5
		//sum1= 1+2=4+5 =12 (sum of digits/values in array)
		//sum2= 1+2+3+4+5 = 15 (sum of values of array within range 1 to 5)
		//missing number = sum2 - sum1 = 15-12 =3
		
		int sum1 =0;
		for(int i=0;i<=a.length-1;i++)
		{
			sum1 = sum1 +a[i];
		}
		System.out.println("sum of elements in array: "+sum1);
		
		//sum of numbers from 1 to 5 - (1+2+3+4+5)
		int sum2=0;
		for(int i=1;i<=5;i++)   //here we are not using indexing, i is just variable.
		{
			sum2 = sum2 + i;
		}
		System.out.println("Sum of range of elements: "+sum2);
		System.out.println("missing number: "+(sum2-sum1));
		
		
		

	}

}
