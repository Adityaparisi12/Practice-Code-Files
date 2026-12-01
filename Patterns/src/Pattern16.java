
public class Pattern16
{
	public static void main(String[] args) 
	{
		/*
		 
		A
		BB
		CCC
		DDDD
		EEEEE
		
		*/
		
		for(int i=65;i<=69;i++)
		{
			for(int j=65;j<=i;j++)
			{
				System.out.print((char)i);
			}
			System.out.println();
		}
	}
}
