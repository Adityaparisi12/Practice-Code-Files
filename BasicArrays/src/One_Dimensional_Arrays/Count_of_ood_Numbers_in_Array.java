package One_Dimensional_Arrays;
public class Count_of_ood_Numbers_in_Array 
{
	// count odd numbers in an array
	public static void main(String[] args) 
	{
		int arr[]= {1,2,3,4,5};
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2!=0)
			{
				count++;
			}
		}
		System.out.println(count);
	}
}
