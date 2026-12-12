package Hard;

import java.util.HashMap;

public class Repeating_Missing_Number 
{
	public static void main(String[] args)
	{
		// Extreme Brute force Approach Method.
		
//		int arr[]={3,5,4,1,1};
//		int repeating=-1;
//		int missing=-1;
//		for(int i=1;i<=arr.length;i++)
//		{
//			int count=0;
//			for(int j=0;j<arr.length;j++)
//			{
//				if(arr[j]==i)
//				{
//					count++;
//				}
//			}
//			if(count==2)
//			{
//				repeating=i;
//			}
//			else if(count==0)
//			{
//				missing=i;
//			}
//			if(missing!=-1 && repeating!=-1)
//			{
//				break;
//			}
//		}
//		System.out.println(repeating);
//		System.out.println(missing);
		
		// we can solve it using better approach rather than brute force.
		
		int arr[]= {3,5,4,1,1};
		int repeating=-1;
		int missing=-1;
		HashMap<Integer,Integer> map=new HashMap<>();
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i], 1);
			}
		}
		for(int i=0;i<arr.length;i++)
		{
			if(!map.containsKey(i))
			{
				missing=i;
			}
			else if(map.get(i)==2)
			{
				repeating=i;
			}
		}
		System.out.println(missing);
		System.out.println(repeating);
		
		// the time complexity for these is O(N). space complexity is O(1)
	}
}
