package Two_Dimesional_Arrays;
import java.util.*;
public class Search_An_Element 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int m=sc.nextInt();
		
		int arr[][]=new int[n][m];
		
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				arr[i][j]=sc.nextInt();
			}
		}
		int target=sc.nextInt();
		boolean found=false;
		for(int i=0;i<n;i++)
		{
			for(int j=0;j<m;j++)
			{
				if(arr[i][j]==target)
				{
					System.out.print("("+i+","+j+")");
					found=true;
					break; // exists the inner loop
				}
			}
			if(found)
			{
			break; // exists from the outer loop
			}
		}
		if(!found)
		{
			System.out.println("-1");
		}
		sc.close();
	}
}
