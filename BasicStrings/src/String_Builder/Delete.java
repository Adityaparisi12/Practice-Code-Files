package String_Builder;

public class Delete 
{
	// Delete characters at specific position
	public static void main(String[] args) 
	{
		StringBuilder sb=new StringBuilder("Hello");
		
		sb.delete(1, 3);
		// deleted 2 and 3
		System.out.println(sb);
	}
}
