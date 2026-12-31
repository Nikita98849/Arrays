import java.util.*;

public class DiffFirstElement     //unsorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];     //1,6,43,2,4,6,10
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		int min1=Integer.MAX_VALUE;
		int max1=Integer.MIN_VALUE;

		for(int ele:arr)
		{
			if(ele>max1)
			{
				max1=ele;
			}
			else if(ele<min1)
			{
               min1=ele;
			}
		}
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("Min1 :"+min1+"\n"+"Max1 :"+max1);
		System.out.println("Difference Between First Smallest And First LArgest Elements :"+(max1-min1));
	}
}
