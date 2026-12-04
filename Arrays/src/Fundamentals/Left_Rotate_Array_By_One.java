package Fundamentals;

public class Left_Rotate_Array_By_One 
{
	public static void main(String[] args) 
	{
//		int arr[]= {1,2,3,4,5};
//		
//		int temp=arr[0];
//		
//		for(int i=1;i<arr.length;i++)
//		{
//			System.out.print(arr[i]+" ");
//		}
//		System.out.println(temp);
		
		int arr[]= {1,2,3,4,5};
		rotateArray(arr);
		
		
	}
	
	public static void rotateArray(int arr[])
	{
		int temp=arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
		
		System.out.println(temp);
	}
}
