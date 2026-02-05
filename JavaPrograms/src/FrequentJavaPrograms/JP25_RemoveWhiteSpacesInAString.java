package FrequentJavaPrograms;

public class JP25_RemoveWhiteSpacesInAString {

	public static void main(String[] args) {
		// How To Remove White Spaces in a String
		
		String str = "Java   progra mming   sele nium   automation";
		System.out.println("Before removing the white spaces: "+str);
		str= str.replaceAll("\\s", "");
		System.out.println("After removing the white spaces: "+str); //Javaprogrammingseleniumautomation

	}

}
