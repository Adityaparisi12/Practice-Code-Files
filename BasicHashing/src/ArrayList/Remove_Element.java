package ArrayList;
import java.util.*;
public class Remove_Element
{
	public static void main(String[] args) 
	{
		ArrayList<String> list=new ArrayList<>();
		
		list.add("Aditya");
		list.add("parisi");
		list.add("hindu");
		list.add("chandan");
		list.add("vasista");
		
		
		System.out.println(list.remove(2));
		
		System.out.println(list);
	}
}
