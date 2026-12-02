package Function_Basics;

public class sum_of_digits 
{
	public static void main(String[] args) 
	{
		int sum=sumofDigits(123);
		System.out.println(sum);
	}
	
	public static int sumofDigits(int num)
	{
		int sum=0;
		while(num>0)
		{
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		return sum;
	}
}
