import java.util.*;

public class SecondSmallestEvenSorted //sorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
	    for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

	    Arrays.sort(arr);
	    int min1=Integer.MAX_VALUE;
	    int min2=min1;

	    for(int ele:arr)
	    {
	    	if(ele%2==0)
	    	{
	    		if(min1==Integer.MAX_VALUE) min1=ele;
	    		else if(ele!=min1 && ele<min2) min2=ele;
	    	}

	    }
	    System.out.println(Arrays.toString(arr));
	    System.out.println("Min1 :"+min1);
	    System.out.println("Min2 :"+min2);

	}
}