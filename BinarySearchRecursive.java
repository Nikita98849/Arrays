import java.util.*;

public class BinarySearchRecursive
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=1;i<=arr.length;i++) arr[i-1]=i;

		System.out.println(Arrays.toString(arr));

		int search=10;
		int pos=binaryRecursive(arr,search,0,arr.length-1);
		System.out.println((pos!=-1)?search+" found at "+pos:search+" not found");
	}
	public static int binaryRecursive(int arr[],int search,int low,int high)
	{
		if(low>high) return -1;

			int mid=low+(high-low)/2;
			if(arr[mid]==search) return mid;

			else if(arr[mid]>search) return binaryRecursive(arr,search,low,mid-1);

			else return binaryRecursive(arr,search,mid+1,high);

		
	}
}