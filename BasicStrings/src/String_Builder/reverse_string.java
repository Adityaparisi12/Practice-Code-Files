package String_Builder;

public class reverse_string 
{
	public static void main(String[] args) 
	{
		String name="Aditya";
		StringBuilder sb=new StringBuilder(name);
		sb.reverse();
		System.out.println(sb);
	}
}
