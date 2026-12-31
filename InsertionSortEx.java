import java.util.*;

public class InsertionSortEx  //shift
{
	public static void main(String[] args) {
		
		int arr[]={10,5,3,6,2,1,7,9,8,0};
		System.out.println("Before :"+Arrays.toString(arr));

		insertionSort(arr,arr.length);
		System.out.println("After :"+Arrays.toString(arr));

	}
	public static void insertionSort(int arr[],int n)
	{
		for(int i=1;i<n;i++)
		{
			int key=arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>key)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
	}
}