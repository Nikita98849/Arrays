import java.util.*;

public class LeetCode35
{
	public static void main(String[] args) {
		
		int arr[]={1,3,5,6};
       
       int i=serach(arr,7);
       System.out.println(i);
	}
	public static int serach(int arr[],int key)
	{
		int index=0;

		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>key)
			{
				index=i;
				break;
			}
			if(arr[i]==key)
			{
				index=i;
				break;
			}
			
		}
		if(arr[arr.length-1]<key) return arr.length;
		return index;
	}
}