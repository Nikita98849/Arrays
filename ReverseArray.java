import java.util.*;

public class ReverseArray
{
	public static void main(String[] args) {
		
		int arr[]={10,28,3,11,25,67,90,55,90};//8
		System.out.println(Arrays.toString(arr));

		rotateArray(arr);
		System.out.println(Arrays.toString(arr));

		rotatateHalfEle(arr);
		System.out.println(Arrays.toString(arr));

		rotateTwoSideEle(arr);
		System.out.println(Arrays.toString(arr));


	}
	public static void rotateTwoSideEle(int arr[])
	{
		int i=0,j=(arr.length-1)/2;
		int k=j+1;
		int l=arr.length-1;

		while(i<j)
		{
			int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
				j--;
		}
		while(k<l)
		{
			int temp=arr[k];
				arr[k]=arr[l];
				arr[l]=temp;
				k++;
				l--;
		}


	}
	public static void rotatateHalfEle(int arr[])
	{
		int i=0,j=(arr.length-1)/2;
		while(i<j)
		{
			int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
				j--;
		}
	}
	public static void rotateArray(int arr[])
	{
		int i=0,j=arr.length-1;
		while(i<j)
		{
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				i++;
				j--;
		}
	}
}