import java.util.*;

public class InsertEleOfStart
{
	public static void main(String[] args) {
		
		int arr[]={10,20,30,40,50};
	    System.out.println("Before :"+Arrays.toString(arr));

		int newele=70;
		arr=addElement(arr,newele);
		System.out.println("After :"+Arrays.toString(arr));

	}
	public static int[] addElement(int arr[],int newele)
	{
		int newArr[]=new int[arr.length+1];
		newArr[0]=newele;
		for(int i=1;i<newArr.length;i++)
		{
			newArr[i]=arr[i-1];
		}
		
		return newArr;
	}
}