import java.util.*;

public class SecondSmallestEleSorted       //sorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		Arrays.sort(arr);
		int min1=Integer.MAX_VALUE,min2=min1;
		min1=arr[0];
		min2=min1;
		for(int i=1;i<arr.length;i++)
		{
			if(arr[i]!=min1)
			{
				min2=arr[i];
				break;
			}
			
		}
		System.out.println(Arrays.toString(arr));
		System.out.println("Min1 :"+min1);
		System.out.println("Min2 : "+min2);

	}
}