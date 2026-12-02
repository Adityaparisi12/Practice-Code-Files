package Function_Basics;

public class swapping_of_two_numbers 
{
	public static void main(String[] args) 
	{
//		int a=10;
//		int b=20;
//		
//		int temp=a;
//		 a=b;
//		 b=temp;
//		 
//		 System.out.println("a is "+a);
//		 System.out.println("b is "+b);
		
		swap(5,6);
		
		
	}
	
	public static void swap(int a, int b)
	{
		int temp=a;
		a=b;
		b=temp;
		
		System.out.println(a);
		System.out.println(b);
	}
}
