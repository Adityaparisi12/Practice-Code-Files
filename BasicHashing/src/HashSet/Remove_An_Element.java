package HashSet;
import java.util.*;
public class Remove_An_Element 
{
	public static void main(String[] args)
	{
		HashSet<String> set=new HashSet<>();
		
		set.add("volvo");
		set.add("bmw");
		set.add("ford");
		set.add("bmw");
		set.add("mazda");
		
		set.remove(3);
		
		System.out.println(set);
	}
}
