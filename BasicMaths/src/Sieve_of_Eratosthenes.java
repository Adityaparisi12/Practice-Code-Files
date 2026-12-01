import java.util.*;
public class Sieve_of_Eratosthenes
{
	// Given a Number N, print All primes till N
	public static void main(String[] args) 
	{
		int n=50;
		
		boolean arr[]=new boolean[n+1];
		Arrays.fill(arr, true);
		
		arr[0]=false;
		arr[1]=false;
		
		for(int i=2;i*i<=n;i++)
		{
			if(arr[i])
			{
				for(int j=i*i;j<=n;j=j+i)
				{
					arr[j]=false;
				}
			}
		}
		System.out.println("prime Numbers are");

		for(int i=2;i<=n;i++)
		{
			if(arr[i])
			{
				System.out.println(i+" ");
			}
		}
		
	}
}
