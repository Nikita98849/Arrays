import java.util.*;

public class FirstLArgestOddElement //sorted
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

        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int max1=arr[arr.length-1];
		for(int i=arr.length-1;i>=0;i--)
		{
			if(arr[i]%2!=0)
			{
				max1=arr[i];
				break;
			}
		}
		System.out.println("Min1 :"+max1);
	}
}