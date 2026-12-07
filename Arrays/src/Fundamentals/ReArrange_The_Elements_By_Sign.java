package Fundamentals;

public class ReArrange_The_Elements_By_Sign {

	public static void main(String[] args) 
	{
		int arr[]= {1, -1, -3, -4, 2, 3};
		int n=arr.length;
		int parisi=0;
		int temp[]=new int[n];
		
		for(int i=0;i<n;i++)
		{
			if(arr[i]<0)
			{
				temp[parisi]=arr[i];
				parisi++;
			}
		}
		int neg=0;
		int pos=0;
		for(int i=0;i<n;i++)
		{
			if(i%2==0)
			{
		    while(arr[pos]<0)
			{
				pos++;
			}
		    System.out.print(arr[pos]+" ");
		    pos++;
		}
			else
			{
				System.out.print(temp[neg]+" ");
				neg++;
			}
		}
	}

}
