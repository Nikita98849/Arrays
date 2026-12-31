import java.util.*;

public class FirstHighestRepeatingEle
{
	public static void main(String[] args) {
		
		int arr[]={1,10,2,6,5,4,2,1,2,3,5,3,1,6,5,11,12,1,2};

		System.out.println(Arrays.toString(arr));
		int max[]=FirstHighest(arr);
		System.out.println("\n\n"+max[0]+" : "+max[1]);

	}

	public static int[] FirstHighest(int arr[])
	{
		int max=Integer.MIN_VALUE;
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
          	if(count>max) 
          	{
          		max=count;
          		ele=arr[i];
          	}
          	
          }
          return new int[]{ele,max};

	}
}
