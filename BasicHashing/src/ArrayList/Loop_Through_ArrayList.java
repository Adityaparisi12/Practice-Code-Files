package ArrayList;
import java.util.*;
public class Loop_Through_ArrayList 
{
	public static void main(String[] args) 
	{
		ArrayList<String> list=new ArrayList<>();
		
		list.add("Aditya");
		list.add("parisi");
		list.add("hindu");
		list.add("chandan");
		list.add("vasista");
		
		
//		for(int i=0;i<list.size();i++)
//		{
//			System.out.println(list.get(i));
//		}
		
		// for each loop
		
		for(String i:list)
		{
			System.out.println(i);
		}
	}
}
