package Function_Basics;

public class Power 
{
	public static void main(String[] args) 
	{
		int v=power(2,3);
		System.out.println(v);
	}
	
	public static int power(int base, int exponent)
	{
		int k=(int) Math.pow(base,exponent);
		return k;
	}
}
