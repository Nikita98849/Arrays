import java.util.*;

public class CountNoDivisibleBy5
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];

		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*100);
		int count=0;

       System.out.println(Arrays.toString(arr));
		for(int ele:arr)
		{
			if(ele%5==0 && ele!=0)
			{
				System.out.print(ele+" ");
				count++;
			}
		}

		System.out.println("Count :"+count);
		
	}
}