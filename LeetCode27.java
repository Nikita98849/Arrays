import java.util.*;

public class LeetCode27
{
	public static void main(String[] args) {
		
		int arr[]={3,2,2,3};

		System.out.println(Arrays.toString(arr));
       
        int val=3;
		int n=remove(arr,val);
		System.out.println(n);
		System.out.println(Arrays.toString(arr));

	}
	public static int remove(int nums[],int val)
	{
		int i=0,j=0;
		while(i<nums.length)
		{
			if(nums[i]!=val)
			{
                nums[j]=nums[i];
                j++;
			}
			i++;
		}
		return j;
	}
}