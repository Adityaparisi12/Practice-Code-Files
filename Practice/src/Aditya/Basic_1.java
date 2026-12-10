package Aditya;

import java.util.HashMap;

public class Basic_1 
{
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
		
		int maxFreq=0;
		
		int max=-1;
		
		for(int parisi:map.keySet())
		{
			if(map.get(parisi)>maxFreq)
			{
				maxFreq=map.get(parisi);
				max=parisi;
			}
			else if(map.get(parisi)==maxFreq)
			{
				if(parisi<max)
				{
					max=parisi;
				}
			}
		}
		System.out.println(maxFreq);
	}
}
