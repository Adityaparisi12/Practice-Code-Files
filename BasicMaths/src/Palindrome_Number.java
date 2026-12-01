import java.util.*;
public class Palindrome_Number 
{
	// palindrome Number
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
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
			System.out.println("Not a Palindrome Number");
		}
		
		sc.close();
	}
}
