package FrequentJavaPrograms;

import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;

public class JP12_Generate_Random_Numbers_Strings {

	public static void main(String[] args) {
	
		//1 - using Random class
		Random rand = new Random();
		//integers
//		int rand_int=rand.nextInt(10);
//		System.out.println(rand_int);
		
//		int rand_int1=rand.nextInt(2147483647);
//		System.out.println(rand_int1);
		
		//boolean
		Boolean randBol=rand.nextBoolean();
		System.out.println(randBol);

		
		//decimals
//		double rand_dbl=rand.nextDouble();  //range 0.0 and less than 1.0
//		System.out.println(rand_dbl);
		
		//2 - Using Math class - random decimal numbers
		System.out.println(Math.random());  //0.3562590338011845
		
		//3 - using Apache commons-lang API , RandomStringUtils class
		String randNum=RandomStringUtils.randomNumeric(5);
		System.out.println(randNum);
		
		String randString=RandomStringUtils.randomAlphabetic(10);
		System.out.println(randString);

	}

}
