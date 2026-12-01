import java.util.*;
public class LCM_of_Two_Numbers 
{
	// lmc of two numbers
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		int k=Math.max(a, b);
		
		for(int i=k;;i++)
		{
			if(i%a==0 && i%b==0)
			{
				System.out.println(i);
				break;
			}
		}
	sc.close();
	}
}
