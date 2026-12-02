package Function_Basics;

public class Palindrome_Number 
{
	public static void main(String[] args) 
	{
		// palindrome number
		
		palindrome(1221);
	}
	
	public static void palindrome(int n)
	{
		int reverse=0;
		int temp=n;
		while(temp>0)
		{
			int digit=temp%10;
			temp=temp/10;
			reverse=reverse*10+digit;
		}
		if(reverse==n)
		{
			System.out.println("Palindrome Number");
		}
		else
		{
			System.out.println("Not an Palindrome Number");
		}
	}
}
