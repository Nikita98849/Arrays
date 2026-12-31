import java.util.*;

public class SmallestNegativeNumber
{
	public static void main(String[] args) {
		
		int arr[]={10,-54,-20,39,-40,27,-48,3,-6,7,20,-1};

        int min=Integer.MAX_VALUE;
		for(int ele:arr)
		{
			if(ele<0)
			{
			     if(ele<min)
			     {
			     	min=ele;
			     }
			}
		}
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("min :"+min);
	}
}