package Aditya;
import java.util.HashMap;
import java.util.Scanner;

public class Basic 
{
	// second Highest Occurring Element 
	
	// Example [1,2,2,3,3,3]
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
            {
                arr[i]=sc.nextInt();
            }

        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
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
       
        
        int maxFrequenecy=0; // stores the highest Frequency.
        int secondmaxFrequency=0; // Stores the second Highest Frequency.
        
        int maxelement=Integer.MIN_VALUE; // stores the element having maximum frequency
        int secondmaxElement=Integer.MIN_VALUE; // stores the element having second-highest frequency
        
        
        for(int parisi:map.keySet())
        {
        	int freq=map.get(parisi);
        	
        	if(freq>maxFrequenecy)
        	{
        		secondmaxFrequency=maxFrequenecy;
        		secondmaxElement=maxelement;
        		
        		maxFrequenecy=freq;
        		maxelement=parisi;
        	}
        	else if(freq > secondmaxFrequency && freq != maxFrequenecy)
            {
        		secondmaxFrequency = freq;
        		secondmaxElement = parisi;
            }
//            else if(freq == secondmaxFrequency && parisi < secondmaxElement)
//            {
//            	secondmaxElement = parisi;
//            }
        }

        System.out.println(secondmaxElement);
        
	}
}
