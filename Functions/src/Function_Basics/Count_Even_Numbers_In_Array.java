package Function_Basics;

public class Count_Even_Numbers_In_Array 
{
	public static void main(String[] args) 
	{
		int arr[]= {1,2,3,4,5,6};
		int k=countEven(arr);
		System.out.println(k);
	}
	
	public static int countEven(int arr[])
	{
		int count=0;
		for(int i=1;i<arr.length;i++)
		{
		if(arr[i]%2==0)
		{
			count++;
		}
		}
		return count;
	}
}
