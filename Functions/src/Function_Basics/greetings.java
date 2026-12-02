package Function_Basics;

public class greetings 
{
//	public static void main(String[] args) 
//	{
//		greetings();
//	}
//	
//	public static void greetings()
//	{
//		System.out.println("Hello World..!!!");
//	}
	
	
	public static void main(String[] args)
	{
		String message=greet();
		System.out.println(message);
	}
	
	public static String greet()
	{
		String greetings="How are you";
		return greetings;
	}
}
