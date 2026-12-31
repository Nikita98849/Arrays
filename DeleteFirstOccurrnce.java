import java.util.*;

public class DeleteFirstOccurrnce
{
	public static void main(String[] args) {
		int arr[]={1,41,5,2,7,3,2,1,1,2,3,1,2,3};

		System.out.println(Arrays.toString(arr));
		System.out.println("Enter element :");
        int ele=new Scanner(System.in).nextInt();
        int c=0;

		/*for(int ele1:arr) 
		{
			if(ele1==ele) c++;
		}
        */
		int newArr[]=new int[arr.length-1];


		int i=0,j=0;
		while(i<arr.length)
		{
			if(arr[i] ==ele && c==0)
			{
				i++;
				c++;
				continue;
			}
			else
			{
				newArr[j++]=arr[i++];
			}
		}
		System.out.println(Arrays.toString(newArr));
	}
	
}