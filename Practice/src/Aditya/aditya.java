package Aditya;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class aditya 
{
	public static void main(String[] args) 
	{
		int arr[]= {2,3,1,3,2};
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
		
		ArrayList<Map.Entry<Integer, Integer>>list=new ArrayList<>(map.entrySet());
		
		list.sort((a,b)->a.getValue()-b.getValue());
		
		for(Map.Entry<Integer, Integer>parisi:list)
		{
			System.out.println(parisi.getKey()+"->"+parisi.getValue()+" ");
		}
	}
}
