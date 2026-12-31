import java.util.*;

public class LeftRotationClockWise //1 2 3 4 5 6 7 8 9 10
{
	public static void main(String[] args) {
		
		int arr[]=new int[10];
		for(int i=1;i<=10;i++) arr[i-1]=i;
		System.out.println(Arrays.toString(arr));

        System.out.println("Enter rotation :");
		int n=new Scanner(System.in).nextInt();
		LeftRotation(arr,n);
		System.out.println(Arrays.toString(arr));

	}
	public static void LeftRotation(int arr[],int n)
	{

		for(int j=1;j<=n;j++)
		{
			int temp=arr[0];
			for(int i=1;i<arr.length;i++)
			{
	              arr[i-1]=arr[i];
			}
			arr[arr.length-1]=temp;
		}
	} 

}