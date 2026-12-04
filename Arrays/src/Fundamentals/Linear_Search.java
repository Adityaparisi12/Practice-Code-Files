package Fundamentals;

public class Linear_Search 
{
	public static void main(String[] args) 
	{
	int arr[]= {2,3,4,5,3};
	int target=3;
	boolean found=false;
	for(int i=0;i<arr.length;i++)
	{
		if(arr[i]==target)
		{
			found=true;
			System.out.println(i);
			break;
		}
	}
	if(!found)
	{
		System.out.println("-1");
	}
	}
}
