import java.util.*;

public class PrimeNumber
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];

		for(int i=0;i<arr.length;i++) arr[i]=i+1;

		System.out.println(Arrays.toString(arr));

		for(int ele:arr)
		{
			if(isPrime(ele))
			{
				System.out.print(ele+" ");
			}
		}
	}
	public static boolean isPrime(int ele)
	{
		if(ele<2) return false;

		for(int i=2;i<=ele/2;i++)
		{
			if(ele%i==0) return false;
		}
		return true;
	}
}