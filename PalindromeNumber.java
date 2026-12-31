import java.util.*;

public class PalindromeNumber
{
	public static void main(String[] args) {
		
		int arr[]=new int[100];

		for(int i=0;i<arr.length;i++)
		{
			int no=(int)(Math.random()*10000);
			if((no+"").length()==4) arr[i]=no;
			else i--;
		}
		System.out.println(Arrays.toString(arr));

		for(int ele:arr)
		{
			if(isPalindrome(ele))
			{
				System.out.print(ele+" ");
			}
		}
	}

	public static boolean isPalindrome(int no)
	{
		int rev=0;
		for(int i=no;i!=0;i/=10)
		{
            rev=rev*10+(i%10);
		}
		return no==rev;
	}
}