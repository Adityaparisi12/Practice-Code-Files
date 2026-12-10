package Aditya;

import java.util.HashMap;

public class Basic_II
{
	public static void main(String[] args) 
	{
		int arr[]={4,4,5,5,6};
		
		 int n=arr.length;
	        HashMap<Integer,Integer>map=new HashMap<>();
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

	        int maxfreq=0;
	        int max=-1;

	        for(int parisi:map.keySet())
	        {
	            int freq=map.get(parisi);
	            if(freq>maxfreq)
	            {
	                maxfreq=freq;
	                max=parisi;
	            }
	            else if(map.get(parisi)==parisi)
	            {
	                if(parisi<max)
	                {
	                    max=parisi;
	                }
	            }
	        }

	         int minfreq=0;
	        int min=-1;

	        for(int parisi1:map.keySet())
	        {
	            int freq1=map.get(parisi1);
	            if(freq1<minfreq)
	            {
	                minfreq=freq1;
	                min=parisi1;
	            }
	            else if(map.get(parisi1)==parisi1)
	            {
	                if(parisi1<min)
	                {
	                    min=parisi1;
	                }
	            }
	        }
	        int k=max+min;

	        System.out.println(k);
	}
}
