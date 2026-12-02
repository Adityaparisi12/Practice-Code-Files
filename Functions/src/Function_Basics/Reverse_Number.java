package Function_Basics;
import java.util.*;
public class Reverse_Number 
{
	public static void main(String[] args) 
	{
		reverseNumber(47589);
	}
	
	static void reverseNumber(int n)
	{
		int reverse=0;
		while(n>0)
		{
			int digit=n%10;
			n=n/10;
			reverse=reverse*10+digit;
		}
		System.out.println(reverse);
	}
}
