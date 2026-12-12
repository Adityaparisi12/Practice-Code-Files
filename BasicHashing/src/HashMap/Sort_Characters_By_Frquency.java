package HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Sort_Characters_By_Frquency 
{
	public static void main(String[] args) 
	{
		// Example tree e has 2 values and t has only one value and r has only one value.
		
		// we have to print from descending order to ascending order we have to use b-a.
		
		// we have to print from ascending to descending to ascending order we have to use a-b.
		
		String name="tree";
		HashMap<Character,Integer>map=new HashMap<>();
		for(int i=0;i<name.length();i++)
		{
			if(map.containsKey(name.charAt(i)))
			{
				map.put(name.charAt(i),map.get(name.charAt(i))+1);
			}
			else
			{
				map.put(name.charAt(i), 1);
			}
		}
		
		List<Map.Entry<Character,Integer>>list=new ArrayList<>(map.entrySet());
		
		list.sort((a,b)->b.getValue()-a.getValue());
		
		for(Map.Entry<Character, Integer>parisi:list)
		{
			for(int i=0;i<parisi.getValue();i++)
			{
				System.out.print(parisi.getKey());
			}
		}
	}
}
