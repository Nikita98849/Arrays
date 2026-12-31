import java.util.*;

public class FirstLargestEvenNumber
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
		System.out.println(Arrays.toString(arr));
		int max1=Integer.MIN_VALUE;

		for(int ele:arr)
		{
			if(ele%2==0)
			{
				System.out.print(ele+" ");
				if(ele>max1)
				{
					max1=ele;
				}
			}
		}
		System.out.println("Max1 :"+max1);
	}
}