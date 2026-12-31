import java.util.*;

public class PerfectNumber
{
	public static void main(String[] args) {
		
		int arr[]={6,24,28,10,86,465,390,26,496};

		for(int ele:arr)
		{
			if(isPerfect(ele))
			{
				System.out.print(ele+" ");
			}
		}
	}

	public static boolean isPerfect(int ele)
	{
		int sum=0;
		for(int i=1;i<=ele/2;i++)
		{
			if(ele%i==0)
			{
				sum+=i;
			}
		}
		return sum==ele;
	}
}