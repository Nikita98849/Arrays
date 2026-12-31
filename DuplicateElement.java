import java.util.*;

public class DuplicateElement
{
	public static void main(String[] args) {
		
		int arr[]={1,10,2,6,5,4,2,1,2,3,5,3,1,6,5,11,12};

		System.out.println(Arrays.toString(arr));
		DuplicateElement(arr);
	}

	public static void DuplicateElement(int arr[])
	{
		boolean b[]=new boolean[arr.length];
          
          for(int i=0;i<arr.length;i++)
          {
          	if(b[i]) continue;

          	int count=1;
          	for(int j=i+1;j<arr.length;j++)
          	{
          		if(arr[i]==arr[j])
          		{
          			count++;
          			b[j]=true;

          		}
          	}
          	if(count>1) System.out.print(arr[i]+" ");
          }

	}
}
