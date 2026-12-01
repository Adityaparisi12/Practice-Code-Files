import java.util.*;
public class Reverse_Number 
{
	public static void main(String[] args) 
	{
		// reverse a Number
		
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int reverse=0;
		while(n>0)
		{
			int digit=n%10;
			n=n/10;
			reverse=reverse*10+digit;
		}
		System.out.println(reverse);
		
		sc.close();
	}
}
