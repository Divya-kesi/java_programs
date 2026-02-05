package FrequentJavaPrograms;

public class JP24_RemoveJunkOrSpecialCharactersInString {

	public static void main(String[] args) {
		// How To Remove Junk or Special Characters in String
		String s = "wel&&^^%%*())*come latin string 0123456789";
		s= s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);   //welcomelatinstring0123456789
		
		
		String s1 = "@#$@#$@ testing #@@$#@#$ Selenium !#@$&&& && Java";
		s1=s1.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s1);  //testingSeleniumJava

	}

}
