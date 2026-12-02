package Problems;

public class Reverse_a_String 
{
	public static void main(String[] args) 
	{
	String name="Hello";
	for(int i=name.length()-1;i>=0;i--)
	{
		System.out.print(name.charAt(i));
	}
	}
}
