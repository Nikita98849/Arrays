import java.util.*;

public class PalindromeString
{
	public static void main(String[] args) {
		
		String arr[]={"nayan","Rajesh","naman","Ravi","nitin","madam"};

		System.out.println(Arrays.toString(arr));

		for(String str:arr)
		{
			if(isPalindrome(str))
			{
				System.out.print(str+" ");
			}
		}
	}

	public static boolean isPalindrome(String ele)
	{
		for(int i=0,j=ele.length()-1;i!=j;i++,j--)
		{
			if(ele.charAt(i)!=ele.charAt(j)) return false;
		}
		return true;
	}
}