package Medium;

import java.util.Scanner;

public class Spiral_Matrix 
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
		
		int top=0;
		int bottom=n-1;
		int left=0;
		int right=m-1;
		
		while(top<=bottom && left<=right)
		{
			// left to right
			
			for(int i=left;i<=right;i++)
			{
				System.out.println(arr[top][i]+" ");
			}
			top++;
			
			// top to bottom
			
			for(int i=top;i<=bottom;i++)
			{
				System.out.println(arr[i][right]+" ");
			}
			right--;
			
			// right to left
			
			if(top<=bottom)
			{
				for(int i=right;i>=left;i--)
				{
					System.out.println(arr[bottom][i]+" ");
				}
				bottom--;
			}
			
			// bottom to top
			
			if(left<=right)
			{
				for(int i=bottom;i>=top;i--)
				{
					System.out.println(arr[i][left]+" ");
				}
				left++;
			}
		}
		sc.close();
	}
}
