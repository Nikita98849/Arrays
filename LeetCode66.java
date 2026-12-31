import java.util.*;

public class LeetCode66
{
	public static void main(String[] args) {
		
		int arr[]={9,9,9};

        System.out.println(Arrays.toString(arr));
		int a[]=addOne(arr);
        System.out.println(Arrays.toString(a));

	}
	public static int[] addOne(int nums[])
	{
		for(int i=nums.length-1;i>=0;i--)
		{
			if(nums[i]<9)
			{
				nums[i]++;
				return nums;
			}
			nums[i]=0;
		}
		if(nums[0]==9)
		{

		}
	int n[]=new int[nums.length+1];
	n[0]=1;
	for(int i=1;i<n.length;i++)
	{
		n[i]=nums[i-1];
		
	}
	return n;
	}
}