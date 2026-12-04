package Two_Pointers;

public class Palindrome_Number 
{
	// Example one is 1,2,3,2,1
	// opposite direction pointers
	public static void main(String[] args)
	{
		int arr[]= {1,2,3,2,1};
		int left=0;
		int right=arr.length-1;
		boolean found=false;
		while(left<right)
		{
			if(arr[left]==arr[right])
			{
				found=true;
			}
			left++;
			right--;
		}
		if(found)
		{
			System.out.println("Palindrome Number");
		}
		else
		{
			System.out.println("Not a Palindrome Number");
		}
	}
}
