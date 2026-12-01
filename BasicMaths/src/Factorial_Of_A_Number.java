import java.util.*;
public class Factorial_Of_A_Number 
{
	// Factorial of a Number
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int fact=1;
		for(int i=1;i<=n;i++)
		{
			fact=fact*i;
		}
		System.out.println(fact);
		
		sc.close();
	}
}
