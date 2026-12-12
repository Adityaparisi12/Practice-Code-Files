package HashMap;

import java.util.HashMap;
import java.util.Map;

public class Sum_of_Highest_and_Lowest_Frequency 
{
	// sum of highest and lowest frequency in an array.
	public static void main(String[] args) 
	{
		int arr[]= {1,2,2,3,3,3};
		int sum=0;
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
		
		int min=Integer.MAX_VALUE;
		int minfreq=0;
		
		for(Map.Entry<Integer, Integer>parisi:map.entrySet())
		{
			if(parisi.getValue()<min)
			{
				min=parisi.getValue();
				minfreq=parisi.getKey();
			}
		}
		sum=sum+min+max;
		System.out.println(sum);
	}
}
