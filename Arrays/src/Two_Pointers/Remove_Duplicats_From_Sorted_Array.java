package Two_Pointers;

import java.util.HashSet;

public class Remove_Duplicats_From_Sorted_Array 
{
	// first i am going with the brute force approach
	public static void main(String[] args)
	{
		int arr[]= {1,1,2,2,3,4,4};
		
		
//		HashSet<Integer>set=new HashSet<>();
//		for(int i=0;i<arr.length;i++)
//		{
//			set.add(arr[i]);
//		}
//		
//		for(int i:set)
//		{
//			System.out.println(i);
//		}
		
		
		// Now let's write the optimal approach
		
		int i=0;
		for(int j=1;j<arr.length;j++)
		{
			if(arr[j]!=arr[i])
			{
				arr[i+1]=arr[j];
				i++;
			}
		}
		for(int k=0;k<=i;k++)
		{
			System.out.println(arr[k]);
		}
	}
}
