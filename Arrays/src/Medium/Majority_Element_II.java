package Medium;

import java.util.HashMap;

public class Majority_Element_II 
{
	public static void main(String[] args)
	{
		int arr[]= {1, 2, 1, 1, 3, 2, 2};
		int n=arr.length;
		
		HashMap<Integer,Integer> map=new HashMap<>();
		for(int i=0;i<n;i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i],map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i],1);
			}
		}
		for(int  parisi:map.keySet())
		{
			if(map.get(parisi)>n/3)
			{
				System.out.println(parisi);
			}
		}
	}
}
