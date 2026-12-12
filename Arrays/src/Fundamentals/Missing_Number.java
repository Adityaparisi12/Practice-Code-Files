package Fundamentals;

public class Missing_Number 
{
	// Note this point.
	
	// Array starts from 0 arr.length;
	
	// Array starts from 1 arr.length+1
	public static void main(String[] args) 
	{
		int arr[]= {0,2,3,1,4};
		
		int sum=0;
		
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		
		int n=arr.length;
		
		int k=n*(n+1)/2;
		int v=k-sum;
		System.out.println(v);
	}
}


