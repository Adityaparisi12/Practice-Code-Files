package HashMap;

import java.util.HashMap;
import java.util.Map;

public class Highest_Occuring_Element_in_An_Array 
{
	// we have to print which one having the highest frequency we have to print that Frequency.
	public static void main(String[] args) 
	{
		int arr[]= {1, 2, 2, 3, 3, 3};
		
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
		
		int max=0;
		int maxfreq=0;
		
		for(Map.Entry<Integer, Integer>parisi:map.entrySet())
		{
			if(parisi.getValue()>max)
			{
				max=parisi.getValue();
				maxfreq=parisi.getKey();
			}
		}
		System.out.println(maxfreq);
	}
}
