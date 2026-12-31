import java.util.*;

public class BubbleSortString
{
	public static void main(String[] args) {
		
		String arr[]={"Anisha","Radhika","Rajesh","Aarati","Aakash","Riya"};

		System.out.println("Before "+Arrays.toString(arr));

         bubbleSort(arr,arr.length);

		System.out.println("After "+Arrays.toString(arr));

	}

	public static void bubbleSort(String arr[],int n)
	{
		for(int i=0;i<n-1;i++)
		{
			for(int j=0;j<n-1-i;j++)
			{
				if(arr[j].compareTo(arr[j+1])>0)
				{
					String temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
	}
}