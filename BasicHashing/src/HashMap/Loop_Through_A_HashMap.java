package HashMap;
import java.util.*;
public class Loop_Through_A_HashMap 
{
	public static void main(String[] args)
	{
		HashMap<String,String> map=new HashMap<>();
		map.put("England", "City");
		map.put("India", "new Delhi");
		map.put("Australia", "Wien");
		map.put("Norway", "Auslia");
		map.put("Norway", "Oslo");
		map.put("USA", "Washington DC");
		
		// printing only keys.
		
//		for(String parisi:map.keySet())
//		{
//			System.out.println(parisi);
//		}
		
		// print only values
		
//		for(String parisi:map.values())
//		{
//			System.out.println(parisi);
//		}
		
		// print key and values at a time.
		
		for(String parisi:map.keySet())
		{
			System.out.println(parisi+"->"+map.get(parisi));
		}
		
		// using map.keySet we can iterate and map.EntrySet also we can iterate.
		
		// we can iterate in two ways.
	}
}
