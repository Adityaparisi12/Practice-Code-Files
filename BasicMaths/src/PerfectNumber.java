import java.util.*;
public class PerfectNumber 
{
	// check whether the number is perfect number or not.
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int sum=0;
		int temp=n;
		for(int i=1;i<n;i++)
		{
			if(temp%i==0)
			{
				sum=sum+i;
			}
		}
		if(sum==n)
		{
			System.out.println("Perfect Number");
		}
		else
		{
			System.out.println("Not a Perfect Number");
		}
		
		sc.close();
	}
}
