import java.util.*;

public class TernarySearchIterative
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=1;i<=arr.length;i++) arr[i-1]=i;

		System.out.println(Arrays.toString(arr));

		int search=0;
		int pos=ternaryIterative(arr,search);
		System.out.println((pos!=-1)?search+" found at "+pos:search+" not found");
	}

	public static int ternaryIterative(int arr[],int search)
	{
		int low=0,high=arr.length-1;

		while(low<=high)
		{
			int mid1=low+(high-low)/3;
			int mid2=high-(high-low)/3;

			if(arr[mid1]==search) return mid1;
			if(arr[mid2]==search) return mid2;

			else if(search<arr[mid1]) high=mid1-1;

			else if(search>arr[mid2]) low=mid2+1;

			else {
				low=mid1+1;
				high=mid2-1;
			}
		}
		return -1;
	}
}