package Function_Basics;

public class Prime_Number 
{
	public static void main(String[] args) 
	{
		primenumber(58);
	}
	
	public static void primenumber(int n)
	{
			int count=0;
		
			for(int i=1;i<=n;i++)
			{
				if(n%i==0)
				{
					count++;
				}
			}
			if(count==2)
			{
				System.out.println("Prime Number");
			}
			else
			{
				System.out.println("Not an Prime Number");
			}
	}
}
