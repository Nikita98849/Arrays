import java.util.*;

public class InsertionSortString 
{
	public static void main(String[] args) {
		
		String arr[]={"vaishnvi","aarati","pooja","nikita","shweta","anisha","divya"};
		System.out.println("Before :"+Arrays.toString(arr));

		insertionSort(arr,arr.length);
		System.out.println("After :"+Arrays.toString(arr));

	}
	public static void insertionSort(String arr[],int n)
	{
		for(int i=1;i<n;i++)
		{
			String key=arr[i];
			int j=i-1;
			while(j>=0 && arr[j].compareTo(key)>0)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
	}
}