package Recursion_Basics;

public class Basic_Programm 
{
	// print number 1 to n.
	public static void main(String[] args) 
	{
		print(1);
	}
	
	public static void print(int n)
	{
		if(n==5) // Base Condition
		{
			System.out.println(5);
			return ;
		}
	{
		System.out.println(n);
		
		// recursive call
		print(n+1);
	}
	}
}
