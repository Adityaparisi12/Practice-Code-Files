package Aditya;
import java.util.*;

public class Basic 
{
	public static void main(String[] args) 
	{
		// palindrome String we have to check.
		
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		char ch[]=s.toCharArray();
		for(int i=ch.length-1;i>=0;i--)
		{
			System.out.println(ch);
		}
		
		
		
	}
}
