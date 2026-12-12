package HashMap;

import java.util.HashMap;
import java.util.Map;

public class Second_Highest_Occuring_Element 
{
	public static void main(String[] args) 
	{
		int arr[]= {4,4,5,5,6,7};
		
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
		
		int secondmax=0;
		int secondmaxfreq=0;
		
		for(Map.Entry<Integer, Integer> kishore:map.entrySet())
		{
			if(kishore.getValue()>secondmax && kishore.getValue()!=max)
			{
				secondmax=kishore.getValue();
				secondmaxfreq=kishore.getKey();
			}
		}
		System.out.println(secondmaxfreq);
	}
}
