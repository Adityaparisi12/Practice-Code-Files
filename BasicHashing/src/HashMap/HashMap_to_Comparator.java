package HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// using comparator we can sort elements either ascending or descending order.

public class HashMap_to_Comparator 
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
				map.put(arr[i], 1);
			}
		}
		
		// we are converting to list. 
		
		// why we are converting to list means we required index based order.
		
		// using key set also we can access or entry set also we can access.
		
		// we can only print value or we can print only key also.
		
		List<Map.Entry<Integer,Integer>>list=new ArrayList<>(map.entrySet());
		
		list.sort((a,b)->a.getValue()-b.getValue());
		
		for(Map.Entry<Integer,Integer>parisi:list)
		{
			System.out.println(parisi.getKey()+"->"+parisi.getValue());
		}
	}
}
