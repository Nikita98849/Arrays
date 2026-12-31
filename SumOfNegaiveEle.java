import java.util.*;

public class SumOfNegaiveEle
{
	public static void main(String[] args) {
		int arr[]={10,-29,-1,2,-5,25,-9,-2,0};

        System.out.println(Arrays.toString(arr));
         int sum=0;

		for(int ele:arr)
		{
			if(ele<0)
			{
				System.out.print(ele+" ");
                sum+=ele;
			}
		}
		System.out.println("SUm of all -ve numbers :"+sum);
	}
}