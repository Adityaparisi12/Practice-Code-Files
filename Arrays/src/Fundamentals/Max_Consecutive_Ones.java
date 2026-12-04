package Fundamentals;

public class Max_Consecutive_Ones 
{
	public static void main(String[] args) 
	{
		int arr[]= {1,1,0,0,1,1,1,0};
		
		int count=0;
		int maxcount=0;
		int k=0;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==1)
			{
				count++;
				k=Math.max(maxcount, count);
			}
			else if(arr[i]!=1)
			{
				count=0;
			}
		}
		System.out.println(k);
	}
}
