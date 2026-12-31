import java.util.*;

public class SecondLargestSorted        //sorted
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		int max1=Integer.MIN_VALUE,max2=max1;
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=(int)(Math.random()*100);
		}

        Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		max1=arr[arr.length-1];
		System.out.println("Max1 :"+max1);
		
		for(int i=arr.length-2;i>=0;i--)
		{
			if(arr[i]!=max1)
			{
				max2=arr[i];
				break;
			}
		}

				System.out.println("Max2 :"+max2);

	}
}