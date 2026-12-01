import java.util.*;
public class Max_Digit_In_A_Number 
{
	// maximum digit in a number
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int max=0;
		while(n>0)
		{
			int digit=n%10;
			n=n/10;
			max=Math.max(max, digit);
		}
		System.out.println(max);
		
		sc.close();
	}
}
