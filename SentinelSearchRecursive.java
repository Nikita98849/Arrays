import java.util.*;

public class SentinelSearchRecursive
{
	public static void main(String[] args) {
		
		int arr[]={10,3,8,2,28,10,1,90,35,35};

		int key=35;
		int temp=0;
		int pos=sentinelRecursive(arr,key,0,temp);

		System.out.println((pos!=-1)?key+" found at "+pos:key+" not found");

	}
	public static int sentinelRecursive(int arr[],int key,int start,int temp)
	{
		if(start==0)
            {
            	temp=arr[arr.length-1];
		        arr[arr.length-1]=key;
            }

		if(arr[start]==key)
		{
			arr[arr.length-1]=temp;

			if(start==arr.length-1 && key !=temp) return -1;

			return start;
		}
		return sentinelRecursive(arr,key,++start,temp);
	} 

}