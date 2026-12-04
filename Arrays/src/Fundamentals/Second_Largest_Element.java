package Fundamentals;

public class Second_Largest_Element 
{
	public static void main(String[] args) 
	{
		int arr[]= {8,8,7,6,5};
		
		int max=Integer.MIN_VALUE;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		
		int secondmax=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>secondmax && arr[i]!=max)
			{
				secondmax=arr[i];
			}
		}
		System.out.println(secondmax);
	}
}
