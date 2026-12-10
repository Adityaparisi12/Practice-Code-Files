package Fundamentals;
import java.util.*;
public class Search_In_Sorted_Array 
{
	public static void main(String[] args) 
	{
		int arr[]= {-1,0,3,5,9,12};
		int target=9;
		boolean found=false;
		// it is a sorted Array. when the sorted Array gives Apply Binary Search.
		
		int low=0;
		int high=arr.length-1;
		
		while(low<=high)
		{
			int mid=(low+high)/2;
			if(arr[mid]==target)
			{
				System.out.println(mid);
				found=true;
				break;
			}
			
			else if(target>arr[mid])
			{
				low=mid+1;
			}
			else
			{
				high=mid-1;
			}
		}
		
		if(!found)
		{
			System.out.println("-1");
		}
	}
}
