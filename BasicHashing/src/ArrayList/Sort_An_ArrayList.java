package ArrayList;
import java.util.*;
public class Sort_An_ArrayList 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> list=new ArrayList<>();
		
		list.add(20);
		list.add(78);
		list.add(63);
		list.add(47);
		list.add(46);
		
		Collections.sort(list);
		
		System.out.println(list);
	}
}
