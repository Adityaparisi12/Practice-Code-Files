package Fundamentals;

import java.util.Scanner;

public class Sort_Colors 
{
	// Example Input: nums = [2,0,2,1,1,0] Output: [0,0,1,1,2,2]
	
	// The array has two 0s, two 1s, and two 2s. Sorting them in-place places all 0s first, then all 1s, then all 2s.
	public static void main(String[] args) 
	{
		// this is the normal approach. time complexity is o(n)2.
		
		// best approach we can do using merge sort.
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int arr[]=new int[n];
		for(int i=0;i<n;i++)
		{
			arr[i]=sc.nextInt();
		}
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]>arr[j])
				{
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
			for(int k=0;k<arr.length;k++)
			{
				System.out.print(arr[k]+" ");
			}
			System.out.println();
		}
		
		
	}
}
