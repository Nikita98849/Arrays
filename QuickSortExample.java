import java.util.*;

public class QuickSortExample
{
	public static void main(String[] args) {
		
		int arr[]={9,3,2,8,5,6,1,0};

        System.out.println(Arrays.toString(arr));
		quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

	}

	public static void quickSort(int arr[],int low,int high)
	{
		if(low<high)
		{
			int pivoteIndex=partition(arr,low,high);
			quickSort(arr,low,pivoteIndex-1);
			quickSort(arr,pivoteIndex+1,high);
		}
	}

	public static int partition(int arr[],int low,int high)
	{
		int pivote=arr[high];

		int i=low-1;
		for(int j=low;j<high;j++)
	    {
	    	if(arr[j]<pivote)
	    	{
	    		i++;
	    		int temp=arr[i];
	    		arr[i]=arr[j];
	    		arr[j]=temp;
	    	}
	    }
	    int temp=arr[high];
	    arr[high]=arr[i+1];
	    arr[i+1]=temp;

	    return i+1;


}

}
