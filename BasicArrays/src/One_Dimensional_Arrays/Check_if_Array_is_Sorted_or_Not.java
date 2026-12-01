package One_Dimensional_Arrays;
public class Check_if_Array_is_Sorted_or_Not 
{
	public static void main(String[] args) 
	{
		int arr[]= {5,4,6,7,8};
		boolean found=true;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>arr[i+1])
			{
				found=false;
				break;
			}
		}
		if(!found)
		{
			System.out.println("Given Array is Not Sorted");
		}
		else
		{
			System.out.println("Given Array is Sorted");
		}
	}
}
