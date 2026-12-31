import java.util.*;

public class LeetCode1
{
	public static void main(String[] args) {
		
		int arr[]={2,11,7,15,17};

        int target=9;
     
     System.out.println(Arrays.toString(arr));

     int a[]=targetElement(arr,target);
     System.out.println(Arrays.toString(a));

    }
    public static int[] targetElement(int arr[],int target)
    {
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>target) continue;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]+arr[j]==target)
				{
					System.out.println(arr[i]+arr[j]);
					return new int[]{i,j};
				}
			}
		}
		return new int[]{};
	}
}

