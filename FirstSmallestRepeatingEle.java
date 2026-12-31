import java.util.*;

public class FirstSmallestRepeatingEle
{
	public static void main(String[] args) {
		
		int arr[]={1,10,2,6,5,4,2,1,2,3,5,3,1,6,5,1,2};

		System.out.println(Arrays.toString(arr));
		int min[]=FirstSmallest(arr);
		System.out.println("\n\n"+min[0]+" : "+min[1]);

	}

	public static int[] FirstSamallest(int arr[])
	{
		int min=Integer.MAX_VALUE;
		boolean b[]=new boolean[arr.length];
          int ele=0;
          for(int i=0;i<arr.length;i++)
          {
          	if(b[i]) continue;

          	int count=1;
          	for(int j=i+1;j<arr.length;j++)
          	{
          		if(arr[i]==arr[j])
          		{
          			count++;
          			b[j]=true;

          		}
          	}
          	System.out.println(arr[i]+" :"+count);
          	if(count<min) 
          	{
          		min=count;
          		ele=arr[i];
          	}
          	
          }
          return new int[]{ele,min};

	}
}
