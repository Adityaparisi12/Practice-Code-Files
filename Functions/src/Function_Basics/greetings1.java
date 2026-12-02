package Function_Basics;

public class greetings1 
{
	public static void main(String[] args) 
	{
		String status=MyGreet("Aditya");
		System.out.println(status);
	}
	
	public static String MyGreet(String name)
	{
		String message="Hello "+name;
		return message;
	}
}
