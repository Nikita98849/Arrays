import java.util.*;

public class FirstSmallestEvenSorted     //sorted
{
	public static void main(String[] args) {

		int arr[]=new int[20];
	    for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);
	    int min1=Integer.MAX_VALUE;

	    Arrays.sort(arr);
	    for(int ele:arr)
	    {
	    	if(ele%2==0)
	    	{
	    		min1=ele;
	    		break;

	    	}
	    }
	    System.out.println(Arrays.toString(arr));
	    System.out.println("Min1 :"+min1);
	}
}