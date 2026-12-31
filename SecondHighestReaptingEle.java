import java.util.*;

public class SecondHighestReaptingEle
{
	public static void main(String[] args) {
		
		int arr[]={1,10,2,6,5,4,2,1,2,3,11,12,1,2,1,10,20,10,1,2};
		System.out.println(Arrays.toString(arr));

		int a[]=SecondHighest(arr);
		System.out.println("\n\n\n"+a[0]+" : "+a[1]);
	}
	public static int[] SecondHighest(int arr[])
	{
		boolean trace[]=new boolean[arr.length];
         
         int max1=Integer.MIN_VALUE,max2=max1;
         
         int ele1=0,ele2=0;

		for(int i=0;i<arr.length;i++)
		{
			if(trace[i]) continue;
			int count=1;
			for(int j=i+1;j<arr.length;j++)
			{
				if(arr[i]==arr[j])
				{
                     count++;
                     trace[j]=true;
				}
			}
			System.out.println(arr[i]+" : "+count);
			if(count>max1) 
			{
				max2=max1;
                ele2=ele1;

				max1=count;
				ele1=arr[i];
			}
			if(count>max2 && count<max1)
			{

				max2=count;
				ele2=arr[i];

			}
			
		}
		return new int[]{ele2,max2};

    }
}
