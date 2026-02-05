package FrequentJavaPrograms;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class JP30_Write_Data_Into_Text_File {

	public static void main(String[] args) throws IOException {
		
//		FileWriter fw = new FileWriter("C:\\Workspaces\\Java programs\\JavaPrograms\\WriteDataIntoFile.txt");
//		BufferedWriter bw = new BufferedWriter(fw);
		
		BufferedWriter bw = new BufferedWriter(new FileWriter("C:\\Workspaces\\Java programs\\JavaPrograms\\WriteDataIntoFile.txt"));
		
		bw.write("Welcome to Java programs");
		bw.newLine();
		bw.write("Welcome to 30th program\n");
		bw.write("Syllabus\n");
		bw.write("Coding");
		
		System.out.println("Finished!!");
		
		bw.close();
		
	}

}
