package Problems;
import java.util.*;
public class Remove_All_Occurrences_of_a_Target_Element 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		int target=sc.nextInt();
		int n=sc.nextInt();
		ArrayList<Integer>list=new ArrayList<>();
		
		for(int i=1;i<=n;i++)
		{
			int num=sc.nextInt();
			list.add(num);
		}
		
		for(int i=list.size()-1;i>=0;i--)
		{
			if(list.get(i)==target)
			{
				list.remove(i);
			}
		}
		
		System.out.println(list);
		
		
	}
}
