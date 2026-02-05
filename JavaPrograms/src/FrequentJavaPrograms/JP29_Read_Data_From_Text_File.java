package FrequentJavaPrograms;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class JP29_Read_Data_From_Text_File {

	public static void main(String[] args) throws IOException {
		
		//1 - using FileReader, BufferedReader
		// Step 1: Create FileReader object pointing to the file
//		FileReader fr = new FileReader("C:\\Workspaces\\Java programs\\JavaPrograms\\ReadDataFromTextFile.txt");
//		
//		// Step 2: Wrap it in BufferedReader for efficient reading
//		BufferedReader br = new BufferedReader(fr);
//		
//		// Step 3: Declare a String to hold each line
//		String str;
//		
//		// Step 4: Read lines one by one in a loop
//		while((str=br.readLine()) != null)
//		{
//			System.out.println(str);
//		}
//		// Step 5: Close the BufferedReader (also closes FileReader)
//		br.close();
		
		//2- using Scanner and File
//		File file = new File("C:\\\\Workspaces\\\\Java programs\\\\JavaPrograms\\\\ReadDataFromTextFile.txt");
//		Scanner sc = new Scanner(file);
//		
//		//while loop
//		while(sc.hasNextLine())  //condition hasNextLine returns T/F
//		{
//			System.out.println(sc.nextLine());
//		}
//		sc.close();
	
		//3 - using Scanner & File  (without loop)
		
		File file = new File("C:\\\\Workspaces\\\\Java programs\\\\JavaPrograms\\\\ReadDataFromTextFile.txt");
		Scanner sc = new Scanner(file);
		
		sc.useDelimiter("\\Z");
		System.out.println(sc.next());
		
		sc.close();
		
		

		

	}

}
