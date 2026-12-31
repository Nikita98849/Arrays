import java.util.*;

public class SecondSmallestEvenElement  //unsorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		int min1=Integer.MAX_VALUE,min2=min1;

		for(int ele:arr)
		{
			if(ele%2==0)
			{
				if(ele<min1)
				{
					min2=min1;
					min1=ele;
				}
				else if(ele!=min1 && ele<min2) min2=ele;
			}
		}
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("Min1 " +min1);
		System.out.println("Min2 " +min2);
	}
}