package FrequentJavaPrograms;

public class JP20_Linear_Search {

	public static void main(String[] args) {
		//searching element in array using linear search
		int a[] = {10,40,30,80,50};
		
		int key = 40;
		
		boolean status = false;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i] == key)
			{
				System.out.println("Element found at " + i);
				status=true;
				break;
			}
		}
		if(status==false)
		{
			System.out.println("Element not found");
		}
		
		
		
	}

}
