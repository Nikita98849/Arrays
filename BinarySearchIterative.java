import java.util.*;
public class BinarySearchIterative
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=1;i<=arr.length;i++) arr[i-1]=i;

		System.out.println(Arrays.toString(arr));

		int search=5;
		int pos=binaryIterative(arr,search);
		System.out.println((pos!=-1)?search+" found at "+pos:search+" not found");

	}

	public static int binaryIterative(int arr[],int search)
	{
		int low=0,high=arr.length-1;

		while(low<=high)
		{
			int mid=low+(high-low)/2;
			if(arr[mid]==search) return mid;

			if(arr[mid]>search) high=mid-1;

			else low=mid+1;

		}
		return -1;
	}
}