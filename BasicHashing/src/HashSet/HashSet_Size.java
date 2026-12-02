package HashSet;
import java.util.*;
public class HashSet_Size 
{
	public static void main(String[] args)
	{
		HashSet<String> set=new HashSet<>();
		
		set.add("volvo");
		set.add("bmw");
		set.add("ford");
		set.add("bmw");
		set.add("mazda");
		
		System.out.println(set.size());
	}
}
