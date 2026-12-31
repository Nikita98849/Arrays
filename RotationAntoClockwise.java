import java.util.*;
                                   // 0 1 2 3 4 5 6 7 8 9
public class RotationAntoClockwise //1 2 3 4 5 6 7 8 9 10
                                   //10 1 2 3 4 5 6 7 8 9
{
	public static void main(String[] args) {
		
		int arr[]=new int[10];
		for(int i=1;i<=10;i++) arr[i-1]=i;
		System.out.println(Arrays.toString(arr));

        System.out.println("Enter rotation :");
		int n=new Scanner(System.in).nextInt();
		AntiClockWiseRotation(arr,n);
		System.out.println(Arrays.toString(arr));
	}
	public static void AntiClockWiseRotation(int arr[],int n)
	{
		for(int i=1;i<=n;i++)
		{
			int temp=arr[arr.length-1];
			for(int j=arr.length-2;j>=0;j--)
			{
				arr[j+1]=arr[j];
			}
			arr[0]=temp;
		}
	}
}