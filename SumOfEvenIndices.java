import java.util.*;

public class SumOfEvenIndices
{
	public static void main(String[] args) {
		
		int arr[]=new int[8];
		for(int i=0;i<arr.length;i++) arr[i]=(int)(Math.random()*10);
		int sum=0;

		System.out.println(Arrays.toString(arr));

		for(int i=0;i<arr.length;i++)
		{
			if(i%2==0)
			{
				System.out.print(arr[i]+" ");
                 sum+=arr[i];
			}
		}
		System.out.println("\nSum Of Even indices Elements :"+sum);
	}
}