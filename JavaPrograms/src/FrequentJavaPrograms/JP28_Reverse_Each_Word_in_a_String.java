package FrequentJavaPrograms;

public class JP28_Reverse_Each_Word_in_a_String {

	public static void main(String[] args) {
		// 1- logic
//		String str="Welcome To Java";  //original string
//		String[] words=str.split(" ");  //splitting string into words and store it in String array.
//		String reverseStr="";
//		for(String w:words)
//		{
//			String reverseWord ="";
//			for(int i=w.length()-1;i>=0;i--)
//			{
//				reverseWord =reverseWord +w.charAt(i);
//			}
//			reverseStr=reverseStr+reverseWord+" ";			
//		}
//		System.out.println("Reverse String is : "+reverseStr);
		
		//2 - using 
		String str="Welcome To Java";
		String[] words=str.split("\\s"); // " " & "\\s" both are same s means space
		String reverseWord="";
		for(String w:words)
		{
			StringBuilder sb = new StringBuilder(w);
			sb.reverse();	
			reverseWord = reverseWord + sb.toString()+" ";
		}
		System.out.println("Reverse string is: "+reverseWord);



	}

}
