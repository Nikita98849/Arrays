import java.util.*;

public class ReverseArrayWithoutNew
{
	public static void main(String[] args) {
		
		        //  0  1  2  3  4  5
		int arr[]={10,30,50,70,50,20};
		System.out.println(Arrays.toString(arr));

		for(int i=0,j=arr.length-1;i<j;i++,j--)
		{
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		}
		System.out.println(Arrays.toString(arr));

	}
}