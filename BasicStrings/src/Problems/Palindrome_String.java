package Problems;
import java.util.*;
public class Palindrome_String 
{
	public static void main(String[] args) 
	{
		String name="hannah";
		int k=name.length()-1;
		boolean found=true;
		
		for(int i=0;i<k;i++,k--)
		{
			if(name.charAt(i)!=name.charAt(k))
			{
				found=false;
				break;
			}
		}
		if(found)
		{
			System.out.println("Palindrome");
		}
		else
		{
			System.out.println("Not an Palindrome");
		}
	}
}
