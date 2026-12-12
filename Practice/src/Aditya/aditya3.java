package Aditya;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class aditya3 
{
	// the programm is about Highest occuring frequency in an array
	public static void main(String[] args)
	{
		int arr[]= {1,2,2,3,3,3};
		int n=arr.length;
		HashMap<Integer,Integer>map=new HashMap<>();
		for(int i=0;i<n;i++)
		{
			if(map.containsKey(arr[i]))
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
			else
			{
				map.put(arr[i],1);
			}
		}
		
		int max = 0;
		int element = -1;

		for(Map.Entry<Integer,Integer> parisi : map.entrySet())
		{
		    if(parisi.getValue() > max)
		    {
		        max = parisi.getValue();
		        element = parisi.getKey();
		    }
		}

		System.out.println(max);
	}
}
