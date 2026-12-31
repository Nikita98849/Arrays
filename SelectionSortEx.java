import java.util.*;

public class SelectionSortEx   //swap
{ 
	public static void main(String[] args) {
		 int arr[]={9,3,5,6,1,2,7,2,0};

		 System.out.println("Before :"+Arrays.toString(arr));

		 SelectionSort(arr,arr.length);
		 System.out.println("After :"+Arrays.toString(arr));

	}
	public static void SelectionSort(int arr[],int n)
	{
		for(int i=0;i<n-1;i++)
		{
			int min=i;
			for(int j=i+1;j<n;j++)
			{
				if(arr[j]<arr[min])
				{
					min=j;
				}
			}
			if(i==min) continue;
			int temp=arr[min];
			arr[min]=arr[i];
			arr[i]=temp;
		}
	}
}

