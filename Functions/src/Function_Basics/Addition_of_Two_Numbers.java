package Function_Basics;
import java.util.*;
public class Addition_of_Two_Numbers 
{
//	public static void main(String[] args) 
//	{
//		sum();
//		sum();
//	}
//	
//	public static void sum()
//	{
//		Scanner sc=new Scanner(System.in);
//		int num1=sc.nextInt();
//		int num2=sc.nextInt();
//		int sum=num1+num2;
//		System.out.println(sum);
//	}
	
	// after the return statement if we write anything it is not going to consider. and it shows the error.
	
	// return means function over.
	
	
//	public static void main(String[] args) 
//	{
//		int ans=sum();
//		System.out.println(ans);
//	}
//	
//	
//	public static int sum()
//	{
//		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter Number 1:-");
//		int num1=sc.nextInt();
//		System.out.println("Enter Number 2:-");
//		int num2=sc.nextInt();
//		int sum=num1+num2;
//		return sum;
//	}
	
	
	public static void main(String[] args) 
	{
		int answer=sum(4,5);
		System.out.println(answer);
	}
	
	public static int sum(int num1,int num2)  // parameters we are passing..
	{
		return num1+num2;
	}
}
