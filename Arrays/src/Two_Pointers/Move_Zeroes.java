package Two_Pointers;

public class Move_Zeroes 
{
	// Move All zeroes to the end while maintaining the order of non zero elements.
	
	
	
	public static void main(String[] args) 
	{
		// first i will try to write the brute force approach.
		
//		int arr[]= {0,1,0,3,1,2};
//		
//		int temp[]=new int[arr.length];
//		int k=0;
//		for(int i=0;i<arr.length;i++)
//		{
//			if(arr[i]!=0)
//			{
//				temp[k]=arr[i];
//				k++;
//			}
//		}
//		
//		for(int i=0;i<temp.length;i++)
//		{
//			arr[i]=temp[i];
//		}
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			System.out.print(arr[i]+" ");
		
		
		
//		}
		
		// i will try to write the optimal approach..
		// same direction two pointer approach technique...
		int arr[]= {0,1,0,3,1,2};
		int i=0;
		
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]!=0)
			{
				int temp=arr[j];
				arr[j]=arr[i];
				arr[i]=temp;
				i++;
			}
		}
		
		for(int k=0;k<arr.length;k++)
		{
		System.out.println(arr[k]+" ");
		}
		
	}
}
