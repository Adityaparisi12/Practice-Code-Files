import java.util.*;
public class GCD_of_Two_Numbers
{
	// GCD of two Number
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		
		ArrayList<Integer>list1=new ArrayList<>();
		ArrayList<Integer>list2=new ArrayList<>();
		for(int i=1;i<=a;i++)
		{
			if(a%i==0)
			{
				list1.add(i);
			}
		}
		for(int i=1;i<=b;i++)
		{
			if(b%i==0)
			{
				list2.add(i);
			}
		}
	    list1.retainAll(list2);
	    int max=Collections.max(list1);
	    System.out.println(max);
		
	    sc.close();
	}
}
