import java.util.*;

public class TernarySearchRecursive
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=1;i<=arr.length;i++) arr[i-1]=i;

		System.out.println(Arrays.toString(arr));

		int search=20;
		int pos=ternaryRecursive(arr,search,0,arr.length-1);
		System.out.println((pos!=-1)?search+" found at "+pos:search+" not found");
	}
	public static int ternaryRecursive(int arr[],int search,int low,int high)
	{
		   if(low>high) return -1;

			int mid1=low+(high-low)/2;
			int mid2=high-(high-low)/2;

			if(arr[mid1]==search) return mid1;
			if(arr[mid2]==search) return mid2;

			else if(search<arr[mid1]) return ternaryRecursive(arr,search,low,mid1-1);

			else if(search>arr[mid2]) return ternaryRecursive(arr,search,mid2+1,high);

			else return ternaryRecursive(arr,search,mid1+1,mid2-1);
		
	}
}