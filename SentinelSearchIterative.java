import java.util.*;

public class SentinelSearchIterative
{
	public static void main(String[] args) {
		
		int arr[]={10,3,8,2,28,10,1,90,30,35};

		int key=35;
		int pos=sentinelIterative(arr,key);
		System.out.println((pos!=-1)?key+" found at "+pos:key+" not found");

	}
	public static int sentinelIterative(int arr[],int key)
	{
		int temp=arr[arr.length-1];
		arr[arr.length-1]=key;
		int i=0;
		while(arr[i]!=key)
		{
             i++;
		}
		arr[arr.length-1]=temp;
		if(i<arr.length-1 || arr[i]==key )
		{
			return i;
		}
		return -1;
	} 

}