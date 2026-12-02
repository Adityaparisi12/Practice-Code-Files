package HashSet;
import java.util.*;
public class Loop_Through_HashSet 
{
	public static void main(String[] args) 
	{
		HashSet<String> set=new HashSet<>();
		
		set.add("volvo");
		set.add("bmw");
		set.add("ford");
		set.add("bmw");
		set.add("mazda");
		
		for(String i:set)
		{
			System.out.println(i);
		}
	}
}
