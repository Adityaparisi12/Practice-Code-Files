package Aditya;

import java.util.HashMap;

public class parctice_1 
{
	public static void main(String[] args) 
	{
		int arr[]= {7, 0, 0, 1, 7, 7, 2, 7, 7};
		//      key-value
		HashMap<Integer,Integer>map=new HashMap<>();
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
		
		for(int key:map.keySet())
		{
			if(map.get(key)>arr.length/2)
			{
				System.out.println(key);
			}
		}
		
	}
}
