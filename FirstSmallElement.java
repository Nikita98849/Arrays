import java.util.*;

public class FirstSmallElement
{
	public static void main(String[] args) {
		
		int arr[]=new int[20];
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++)
		{
			int no=(int)(Math.random()*100);
			arr[i]=no;
			if(arr[i]<min)
			{
				min=arr[i];
			}

		}
		System.out.println(Arrays.toString(arr));
		System.out.println("MAx :"+min);
		
	}
}