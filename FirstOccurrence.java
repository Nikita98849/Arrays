import java.util.*;

public class FirstOccurrence
{
	public static void main(String[] args) {
		
		int arr[]={20,40,10,10,03,6,3,5,3,1,90,76,35};

		System.out.println(Arrays.toString(arr));

		System.out.println("Enter no.");
		int no=new Scanner(System.in).nextInt();


		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==no)
			{
				System.out.print("FirstOccurrence index :"+i);
				break;
			}
		}


	}
}