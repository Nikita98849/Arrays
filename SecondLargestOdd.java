import java.util.*;

public class SecondLargestOdd //sorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		for(int i=0;i<arr.length;i++)
		{
			int no=(int)(Math.random()*100);
			if(no>0 && no<100)
			{
				arr[i]=no;
			}
		}

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int max1=Integer.MIN_VALUE;
        int max2=max1;
        int count=0;

        for(int i=arr.length-1;i>=0;i--)
        {
        	if(arr[i]%2!=0)
        	{
        		if(max1==Integer.MIN_VALUE) max1=arr[i];
        		else if(arr[i]!=max1)
        		{
        			max2=arr[i];
        			break;
        		}
        	}
        	
        } 
        System.out.println("MAx1 :"+max1);
        System.out.println("Max2 :"+max2);
	}
}