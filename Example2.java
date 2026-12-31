import java.util.*;

public class Example2
{
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the Length :");
		int len=sc.nextInt();

		int arr[]=new int[len];

		for(int i=0;i<arr.length;i++)
		{
			System.out.print("\nEnter "+(i+1)+" number in an array :");
			arr[i]=sc.nextInt();
		}
		System.out.println(Arrays.toString(arr));

	}
}