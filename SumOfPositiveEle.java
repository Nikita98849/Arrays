import java.util.*;

public class SumOfPositiveEle
{
	public static void main(String[] args) {
		
		int arr[]={10,20,4,-1,-2,5,-2,38,-10};

		//random no. crete both +ve & -ve --> (int)(Math.random()*200)-100;

		System.out.println(Arrays.toString(arr)+"\n");
		int sum=0;

		for(int ele:arr)
		{
			if(ele>0)
			{
               System.out.print(ele+" ");
               sum+=ele;
			}
		}
		System.out.println("\nSum of all +ve elements :"+sum);

	}
}