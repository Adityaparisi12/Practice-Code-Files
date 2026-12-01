
public class Pattern17 
{
	public static void main(String[] args)
	{	
	int n=5;
    for (int i = 1; i <= n; i++) 
    {
        // 1. Print leading spaces
        for (int j = 1; j <= n - i; j++) 
        {
            System.out.print(" ");
        }

        // 2. Print ascending characters
        char ch = 'A';
        for (int j = 1; j <= i; j++) 
        {
            System.out.print(ch);
            ch++;
        }

        // 3. Print descending characters
        ch -= 2; // Step back from peak letter to start decreasing
        for (int j = 1; j <= i - 1; j++) 
        {
            System.out.print(ch);
            ch--;
        }

        // 4. Move to next line
        System.out.println();
    }
	}
}
