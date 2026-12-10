package Fundamentals;

public class Lower_Bound 
{
	public static void main(String[] args) 
	{
		int arr[]= {3,5,8,15,9};
		int x=9;
		int ans=0;
		int low=0;
		int high=arr.length-1;
		
		while(low<=high)
		{
			int mid=(low+high)/2;
			if(arr[mid]>=x)
			{
				ans=mid;
				high=mid-1;
			}
			else
			{
				low=mid+1;
			}
		}
		System.out.println(ans);
	}
}
