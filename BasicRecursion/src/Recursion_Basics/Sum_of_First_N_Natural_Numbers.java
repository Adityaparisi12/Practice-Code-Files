package Recursion_Basics;

public class Sum_of_First_N_Natural_Numbers 
{
	public static void main(String[] args) 
	{
		System.out.println(sum(5));
	}
	
	public static int sum(int n)
	{
		int sum=0;
		// base condition
		if(n==0)
		{
			return 0 ;
		}
		return n+sum(n-1);
	}
}
