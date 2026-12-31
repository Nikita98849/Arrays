import java.util.*;

public class ExponetialSearchIterative
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++) arr[i]=i+1;

		System.out.println(Arrays.toString(arr));

		int key=2;
		int pos=expSearch(arr,key);
		System.out.println((pos!=-1)?key+" found at "+pos:key+" not found ");
	}

	public static int expSearch(int arr[],int key)
	{
		if(arr[0]==key) return 0;

		int i=1;
		while(i<arr.length && arr[i]<key)
		{
			i*=2;
		}

		return binarySearch(arr,key,i/2,i<arr.length-1?i:arr.length-1);
	}
	public static int binarySearch(int arr[],int key,int low, int high)
	{
		while(low<=high)
		{
			int mid=low+(high-low)/2;

			if(arr[mid]==key) return mid;
			else if(key<arr[mid]) high=mid-1;
			else low=mid+1;
		}
		return -1;
	}
}