import java.util.*;

public class ReverseArrayNew
{
	public static void main(String[] args) {
		
		int arr[]={10,30,50,70,50,20};

       int newArr[]=new int[arr.length];
		for(int i=0,j=arr.length-1;i<newArr.length;i++)
		{
			newArr[i]=arr[j--];
		}
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(newArr));

	}
}