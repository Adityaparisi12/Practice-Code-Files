package HashMap;
import java.util.*;
public class Remove_An_Element 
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
		
		System.out.println(map.remove("England"));
		
		System.out.println(map);
	}
}
