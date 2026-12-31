import java.util.*;

public class SumOfArray
{
	public static void main(String[] args) {
		
		int arr[]=new int[10];
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			int no=(int)(Math.random()*10);
			if(no<=9) arr[i]=no;
             sum+=arr[i];
		}
		System.out.println(Arrays.toString(arr));
		System.out.println("Sum :"+sum);
	}
}