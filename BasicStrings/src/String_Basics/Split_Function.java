package String_Basics;

public class Split_Function 
{
	public static void main(String[] args) 
	{
		String name="Aditya Ravi Kumar";
		
		String arr[]=name.split(" ");
		
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
}
