package String_Builder;

public class Insert 
{
	// the purpose of insert operation is insert characters at particular index.
	public static void main(String[] args) 
	{
		StringBuilder sb=new StringBuilder("Hello");
		
		sb.insert(4, "XX");
		
		System.out.println(sb);
		
	}
}
