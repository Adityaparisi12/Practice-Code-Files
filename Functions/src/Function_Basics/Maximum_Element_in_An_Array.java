package Function_Basics;
import java.util.*;
public class Maximum_Element_in_An_Array 
{
	public static void main(String[] args) 
	{
		int arr[]= {9,8,6,7,4,2};
		int maxnumber=maxNumber(arr);
		System.out.println(maxnumber);
	}
	
	public static int maxNumber(int arr[])
	{
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		return max;
	}
}

