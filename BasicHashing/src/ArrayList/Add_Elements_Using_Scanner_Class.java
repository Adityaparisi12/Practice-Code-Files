package ArrayList;
import java.util.*;
public class Add_Elements_Using_Scanner_Class 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Size");
		int n=sc.nextInt();
		
		List<Integer> list=new ArrayList<>();
		
		System.out.println("Enter the Elements");
		
		for(int i=0;i<n;i++)
		{
			int num=sc.nextInt();
			list.add(num);
		}
		System.out.println(list);
	}
}
