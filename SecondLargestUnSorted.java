import java.util.*;

public class SecondLargestUnSorted        //unsorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		int max1=Integer.MIN_VALUE,max2=max1;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=(int)(Math.random()*100);
		}

        for(int ele:arr)
        {
        	if(ele>max1)
        	{
        		max2=max1;
        		max1=ele;
        	}
        	else if(ele!=max1 && ele>max2) max2=ele;
        }
      Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("Max1 :"+max1);
		System.out.println("Max2 :"+max2);

	}
}