package Fundamentals;

public class Leaders_in_An_Array 
{
	public static void main(String[] args) 
	{
		int arr[]= {10,22,12,3,0,6};
		// brute force approach
//		int temp[]=new int[arr.length];
//		int parisi=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			boolean leader=true;
//			for(int j=i+1;j<arr.length;j++)
//			{
//				if(arr[j]>arr[i])
//				{
//					leader=false;
//					break;
//				}
//			}
//			if(leader==true)
//			{
//				temp[parisi]=arr[i];
//				parisi++;
//			}
//		}
//		for(int i=0;i<parisi;i++)
//		{
//			System.out.print(temp[i]+" ");
//		}
		
		// there is no better solution for this.
		
		// now we can write it in the optimal way..
		int max=Integer.MIN_VALUE;
		int parisi=0;
		int temp[]=new int[arr.length];
		for(int i=arr.length-1;i>=0;i--)
		{
			if(arr[i]>max)
			{
				max=arr[i];
				temp[parisi]=max;
				parisi++;
			}
		}
		for(int i=0;i<parisi;i++)
		{
			System.out.print(temp[i]+" ");
		}
	}
}
