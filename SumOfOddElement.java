import java.util.*;

public class SumOfOddElement
{
	public static void main(String[] args) {
		
		int arr[]=new int[10];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);

		System.out.println(Arrays.toString(arr)+"\n");
		int sum=0;
		for(int ele:arr)
		{
			if(ele%2!=0)
			{
				System.out.print(ele+" ");
				sum+=ele;
			}
		}
		System.out.println("\nSum Of All Odd number :"+sum);
	}
}