import java.util.*;

public class LeetCode26
{
	public static void main(String[] args) {
		
		int arr[]={0,0,1,1,1,1,2,2,3,4};
		System.out.println(Arrays.toString(arr));

		int n=removeDup(arr);
		System.out.println(n);
		System.out.println(Arrays.toString(arr));

	}
	public static int removeDup(int arr[])
	{
		int i=1,j=0;
		while(i<arr.length)
		{
             if(arr[j]!=arr[i])
             {
             	j++;
             	arr[j]=arr[i];
             }
             i++;
		}
		return j+1;
	}
}