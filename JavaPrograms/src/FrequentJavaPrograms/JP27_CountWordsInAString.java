package FrequentJavaPrograms;

import java.util.Scanner;

public class JP27_CountWordsInAString {

	public static void main(String[] args) {
		// How To Count Words in a String
		
//		System.out.println("Enter the string");  //welcome to java
//		Scanner sc = new Scanner(System.in);
//		String s=sc.nextLine();
//		
//		int count=1;
//		
//		for(int i=0;i<s.length()-1;i++)
//		{
//			if((s.charAt(i)==' ') && (s.charAt(i+1)!=' '))
//			{
//				count++;
//			}
//		}
//		System.out.println("number of words in a string : "+count);  //3
		
		//when the user enters an empty string also this program works

		        System.out.println("Enter the string:");  // Prompt user for input
		        Scanner sc = new Scanner(System.in);
		        String s = sc.nextLine();

		        // Trim leading and trailing spaces and check if the string is empty
		        if (s.trim().isEmpty()) 
		        {
		            System.out.println("Number of words in the string: 0");
		        } 
		        else 
		        {
		            int count = 0; // Initialize word count
		            // Count words based on spaces
		            for (int i = 0; i < s.length() - 1; i++) 
		            {
		                if ((s.charAt(i) == ' ') && (s.charAt(i + 1) != ' ')) 
		                {
		                    count++;
		                }
		            }
		            // Add one more to count the last word
		            count++; 
		            System.out.println("Number of words in the string: " + count);
		        }
		    }
		

	}


