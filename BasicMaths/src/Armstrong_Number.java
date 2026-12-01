import java.util.*;
public class Armstrong_Number
{
	// check the number is Armstrong Number or Not
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int count=0;
		int sum=0;
		while(temp>0)
		{
			temp=temp/10;
			count++;
		}
		// Reset temp to original number
		temp=n;
		while(temp>0)
		{
			int digit=temp%10;
			sum=sum+(int)Math.pow(digit,count);
			temp=temp/10;
		}
		if(sum==n)
		{
			System.out.println("Armstrong Number");
		}
		else
		{
			System.out.println("Not an Armstrong Number");
		}
		sc.close();
	}
}
