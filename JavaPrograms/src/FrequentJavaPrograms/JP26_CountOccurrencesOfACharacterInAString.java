package FrequentJavaPrograms;

public class JP26_CountOccurrencesOfACharacterInAString {

	public static void main(String[] args) {
		//How To Count Occurrences of a Character in a String
		
		//find how many times 'a' is repeated
		String s="Java Programming Java oops";
		
		int totalcount= s.length(); //total length of a string
        System.out.println(totalcount); //26 (includes spaces also)
        
		int totalcount_afterRemove = s.replace("a", "").length(); //total length after removing a's
		
		int count= totalcount - totalcount_afterRemove;
		System.out.println("Number of occurances of a is :"+count);   //5
		
		}

}
