package Two_Dimesional_Arrays;
import java.util.*;
public class Column_Wise_Sum 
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

		for(int i=0;i<n;i++)
		{
			int sum=0;
			for(int j=0;j<m;j++)
			{
				sum=sum+arr[j][i];
			}
			System.out.println(sum);
		}
		sc.close();
	}
}
