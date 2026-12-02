package Problems;
import java.util.*;
public class Count_Vowels 
{
	// count vowels and consonents and digits and spaces.
	public static void main(String[] args)
	{
		String name="Java 21 Release";
		int vowelcount=0;
		int consonentcount=0;
		int spacecount=0;
		int digitcount=0;
		for(int i=1;i<name.length();i++)
		{
			if(name.charAt(i)=='a' || name.charAt(i)=='e' || name.charAt(i)=='i' || name.charAt(i)=='o' || 
					name.charAt(i)=='u'|| name.charAt(i)=='A' || name.charAt(i)=='E' || 
					name.charAt(i)=='I' || name.charAt(i)=='O' || name.charAt(i)=='U')
			{
				vowelcount++;
			}
			else if(name.charAt(i)>='0' && name.charAt(i)<='9')
			{
				digitcount++;
			}
			else if(name.charAt(i)==' ')
			{
				spacecount++;
			}
			else
			{
				consonentcount++;
			}
		}
		System.out.println(vowelcount);
		System.out.println(consonentcount);
		System.out.println(digitcount);
		System.out.println(spacecount);
	}
}
