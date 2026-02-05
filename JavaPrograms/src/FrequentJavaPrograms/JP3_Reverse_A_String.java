package FrequentJavaPrograms;

public class JP3_Reverse_A_String {

	public static void main(String[] args) {
		
		//1. Using + String concatenation operator
//		String str="ABCD";
//		String rev="";
//		int len = str.length();  //4
//		for(int i=len-1;i>=0;i--)  // 3 2 1 0 -1
//		{
//			rev=rev+str.charAt(i);  //str.charAt(i) starts from Zero.  //DCBA	
//		}
//		System.out.println("Reverse string is : " + rev);
		
		
		//2. Using Character Array
//		String str="ABCD";
//		String rev="";
//		char a[]=str.toCharArray();
//		int len = a.length;
//		for(int i=len-1;i>=0;i--)
//		{
//			rev=rev+a[i];
//		}
//		System.out.println("Reverse string is : " + rev);
		
		//3. Using StringBuffer class
		String str="ABCD";
		StringBuffer sb = new StringBuffer(str);
		System.out.println(sb.reverse());


	}

}
