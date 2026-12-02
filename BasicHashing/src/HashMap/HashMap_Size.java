package HashMap;
import java.util.*;
public class HashMap_Size 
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
		
		System.out.println(map.size());
	}
}
