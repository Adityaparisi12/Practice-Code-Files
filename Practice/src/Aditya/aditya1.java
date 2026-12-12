package Aditya;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class aditya1 
{
	public static void main(String[] args) 
	{
		String s="tree";
		HashMap<Character,Integer>map=new HashMap<>();
		for(int i=0;i<s.length();i++)
		{
			if(map.containsKey(s.charAt(i)))
			{
				map.put(s.charAt(i), map.get(s.charAt(i))+1);
			}
			else
			{
				map.put(s.charAt(i),1);
			}
		}
		
//		for(Map.Entry<Character, Integer>parisi:map.entrySet())
//		{
//			System.out.println(parisi.getKey()+"->"+parisi.getValue());
//		}
		
		ArrayList<Map.Entry<Character,Integer>>list=new ArrayList<>(map.entrySet());
		
		list.sort((a,b)->b.getValue()-a.getValue());
		
		for(Map.Entry<Character, Integer>parisi:list)
			for(int i=0;i<parisi.getValue();i++)
		{
			System.out.print(parisi.getKey());
		}
		
	}
}
