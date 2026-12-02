package Problems;
import java.util.*;
public class Toggle_Case_of_Every_Character 
{
	// toggle case means upper character will comes to lower case and lower case comes to upper case.
	
	// ASCII values of A to Z is 65 to 90
	
	// ASCII values of a to z is is 97 to 122
	
	public static void main(String[] args) 
	{
		String name="AdItYa_123";
		
		StringBuilder sb=new StringBuilder();
		
		for(int i=0;i<name.length();i++) 
		{
			char ch=name.charAt(i);
			if(ch>='a' && ch<='z')
			{
				sb.append((char)(ch-32));
			}
			else if(ch>='A' && ch<='Z')
			{
				sb.append((char)(ch+32));
			}
			else
			{
				sb.append(ch);
			}
		}
		System.out.println(name);
		System.out.println(sb);
	}
}
