package String_Builder;

public class replace 
{
	// replace a portion
	public static void main(String[] args) 
	{
		String name="Hello";
		StringBuilder sb=new StringBuilder(name);
		sb.replace(0, 2, "Hi");
		System.out.println(sb);
	}
}
