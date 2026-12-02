package ArrayList;

import java.util.ArrayList;

public class Modify_Element
{
	public static void main(String[] args) 
	{
		ArrayList<String> list=new ArrayList<>();
		
		list.add("Aditya");
		list.add("parisi");
		list.add("hindu");
		list.add("chandan");
		list.add("vasista");
		
		list.set(2,"laxman");
		System.out.println(list);
		
		// set is nothing but replace the existing one. and keep new one
	}
}
