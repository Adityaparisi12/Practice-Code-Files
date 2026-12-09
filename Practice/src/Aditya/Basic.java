package Aditya;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Basic 
{
	public static void main(String[] args) 
	{
		String name="tree";
		char ch[]=name.toCharArray();
		HashMap<Character,Integer>map=new HashMap<>();
		for(int i=0;i<ch.length;i++)
		{
			if(map.containsKey(ch[i]))
			{
				map.put(ch[i], map.get(ch[i])+1);
			}
			else
			{
				map.put(ch[i], 1);
			}
		}
		
	//	System.out.println(map);
		
//		for(Character parisi:map.keySet())
//		{
//			System.out.println(parisi+"->"+map.get(parisi));
//		}
		
		
		ArrayList<Character> list=new ArrayList<>(map.keySet());
		
		Collections.sort(list, (a,b)->
		{
			if(!map.get(a).equals(map.get(b)))
			{
				return map.get(b) - map.get(a);
			}
			return a-b;
		});
		
		for(int i = 0; i < list.size(); i++)
        {
            System.out.print(list.get(i)+" ");
        }
	}
}
