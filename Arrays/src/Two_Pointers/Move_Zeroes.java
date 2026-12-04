package Two_Pointers;

public class Move_Zeroes 
{
	// Move All zeroes to the end while maintaining the order of non zero elements.
	
	public static void main(String[] args) 
	{
		int arr[]= {0,1,0,3,1,2};
		
		int i=0;
		
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]!=0)
			{
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
			}
		}
		for(int k=0;k<arr.length;k++)
		{
			System.out.print(arr[k]+" ");
		}
	}
}
